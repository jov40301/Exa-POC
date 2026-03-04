package com.poc.oracle.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Uaa {

    // Fields from UAA_STEP_INSTANCE (si.*)
    private BigDecimal stepKey;
    private BigDecimal flowKey;
    private BigDecimal stepDefineKey;
    private BigDecimal prevStepKey;
    private BigDecimal creatorKey;
    private LocalDateTime createTime;
    private BigDecimal ownerKey;
    private LocalDateTime processTime;
    private BigDecimal isDelegate;
    private BigDecimal status;
    private String apId;
    private String taskId;
    private String docId;
    private BigDecimal stepDefineType;
    private BigDecimal roleKey;
    private BigDecimal iteration;
    private BigDecimal creatorDeptKey;
    private BigDecimal sameDeptRequired;
    private BigDecimal fourEyesRequired;
    private String batchNo;
    private String memo;
    private String txNo;

    // Field from UAA_FLOW_INSTANCE (fi.DOC_DESC)
    private String docDesc;

    // Field from UAA_USER (u.USER_NAME AS CREATOR_NAME)
    private String creatorName;
}