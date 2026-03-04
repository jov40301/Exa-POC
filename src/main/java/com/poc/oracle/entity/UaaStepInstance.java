package com.poc.oracle.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.sql.Timestamp;

@Entity
@Table(name = "UAA_STEP_INSTANCE")
@Data
public class UaaStepInstance {

    @Id
    @Column(name = "STEP_KEY", nullable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long stepKey;

    @Column(name = "FLOW_KEY", nullable = false)
    private Long flowKey;

    @Column(name = "STEP_DEFINE_KEY", nullable = false)
    private Long stepDefineKey;

    @Column(name = "PREV_STEP_KEY", nullable = false)
    private Long prevStepKey;

    @Column(name = "CREATOR_KEY", nullable = false)
    private Long creatorKey;

    @Column(name = "CREATE_TIME", nullable = false)
    private Timestamp createTime;

    @Column(name = "OWNER_KEY")
    private Long ownerKey;

    @Column(name = "PROCESS_TIME")
    private Timestamp processTime;

    @Column(name = "IS_DELEGATE")
    private Integer isDelegate;

    @Column(name = "STATUS", nullable = false)
    private Integer status;

    @Column(name = "AP_ID", nullable = false, length = 8)
    private String apId;

    @Column(name = "TASK_ID", nullable = false, length = 16)
    private String taskId;

    @Column(name = "DOC_ID", nullable = false, length = 32)
    private String docId;

    @Column(name = "STEP_DEFINE_TYPE", nullable = false)
    private Integer stepDefineType;

    @Column(name = "ROLE_KEY", nullable = false)
    private Long roleKey;

    @Column(name = "ITERATION", nullable = false)
    private Integer iteration;

    @Column(name = "CREATOR_DEPT_KEY", nullable = false)
    private Long creatorDeptKey;

    @Column(name = "SAME_DEPT_REQUIRED", nullable = false)
    private Integer sameDeptRequired;

    @Column(name = "FOUR_EYES_REQUIRED", nullable = false)
    private Integer fourEyesRequired;

    @Column(name = "BATCH_NO", length = 30)
    private String batchNo;

    @Column(name = "MEMO", length = 256)
    private String memo;

    @Column(name = "TX_NO", length = 20)
    private String txNo;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "FLOW_KEY", referencedColumnName = "FLOW_KEY", insertable = false, updatable = false)
    private UaaFlowInstance flowInstance;
}