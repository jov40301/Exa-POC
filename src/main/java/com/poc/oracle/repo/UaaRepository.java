package com.poc.oracle.repo;

import com.poc.oracle.entity.Uaa;
import com.poc.oracle.entity.UaaUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UaaRepository extends JpaRepository<UaaUser, Long> {

    @Query(value = """
        SELECT
            si.STEP_KEY            as "stepKey",
            si.FLOW_KEY            as "flowKey",
            si.STEP_DEFINE_KEY     as "stepDefineKey",
            si.PREV_STEP_KEY       as "prevStepKey",
            si.CREATOR_KEY         as "creatorKey",
            si.CREATE_TIME         as "createTime",
            si.OWNER_KEY           as "ownerKey",
            si.PROCESS_TIME        as "processTime",
            si.IS_DELEGATE         as "isDelegate",
            si.STATUS              as "status",
            si.AP_ID               as "apId",
            si.TASK_ID             as "taskId",
            si.DOC_ID              as "docId",
            si.STEP_DEFINE_TYPE    as "stepDefineType",
            si.ROLE_KEY            as "roleKey",
            si.ITERATION           as "iteration",
            si.CREATOR_DEPT_KEY    as "creatorDeptKey",
            si.SAME_DEPT_REQUIRED  as "sameDeptRequired",
            si.FOUR_EYES_REQUIRED  as "fourEyesRequired",
            si.BATCH_NO            as "batchNo",
            si.MEMO                as "memo",
            si.TX_NO               as "txNo",
            fi.DOC_DESC            as "docDesc",
            u.USER_NAME            as "creatorName"
        FROM
            UAA_STEP_INSTANCE si
            JOIN UAA_FLOW_INSTANCE fi
                ON si.FLOW_KEY = fi.FLOW_KEY
            JOIN UAA_USER u
                ON fi.CREATOR_KEY = u.USER_KEY
        WHERE
            (si.FOUR_EYES_REQUIRED = 0 OR (si.FOUR_EYES_REQUIRED = 1 AND si.CREATOR_KEY != :USER_KEY))
            AND (si.SAME_DEPT_REQUIRED = 0 OR (si.SAME_DEPT_REQUIRED = 1 AND si.CREATOR_DEPT_KEY = :DEPT_KEY))
            AND ((si.STATUS = 2 AND si.OWNER_KEY IN (:USER_KEY))
                 OR (si.STATUS = 1 AND si.ROLE_KEY IN (
                     SELECT ROLE_KEY
                     FROM UAA_ROLE_USER
                     WHERE USER_KEY IN (:USER_KEY)
                 )))
            AND si.STEP_DEFINE_TYPE = 3
            AND fi.AP_ID = :AP_ID
            AND fi.TASK_ID = :TASK_ID
        ORDER BY
            fi.CREATE_TIME,
            fi.DOC_ID
    """, nativeQuery = true)
    List<Uaa> queryBySql(@Param("USER_KEY") Integer userKey,
                                         @Param("DEPT_KEY") Integer deptKey,
                                         @Param("AP_ID") String apId,
                                         @Param("TASK_ID") String taskId);
}
