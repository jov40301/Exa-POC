package com.poc.oracle.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

import java.sql.Timestamp;

@Entity
@Table(name = "UAA_FLOW_INSTANCE")
@Data
public class UaaFlowInstance {

    @Id
    @Column(name = "FLOW_KEY", nullable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long flowKey;

    @Column(name = "COMPANY_KEY", nullable = false)
    private Long companyKey;

    @Column(name = "FLOW_SCHEMA_KEY", nullable = false)
    private Long flowSchemaKey;

    @Column(name = "AP_ID", nullable = false, length = 8)
    private String apId;

    @Column(name = "TASK_ID", nullable = false, length = 8)
    private String taskId;

    @Column(name = "DOC_ID", nullable = false, length = 32)
    private String docId;

    @Column(name = "DOC_DESC")
    private String docDesc;

    @Column(name = "CREATOR_KEY", nullable = false)
    private Long creatorKey;

    @Column(name = "CREATE_TIME", nullable = false)
    private Timestamp createTime;

    @Column(name = "CLOSER_KEY")
    private Long closerKey;

    @Column(name = "CLOSE_TIME")
    private Timestamp closeTime;

    @Column(name = "STATUS", nullable = false)
    private Integer status;

    @Column(name = "IS_DELEGATE")
    private Integer isDelegate;

    @Column(name = "REJECT_REASON", length = 512)
    private String rejectReason;

    @Column(name = "BATCH_NO", length = 30)
    private String batchNo;

    @Column(name = "MEMO", length = 256)
    private String memo;

    @Column(name = "TX_NO", length = 32)
    private String txNo;
}