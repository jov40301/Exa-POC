package com.poc.oracle.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

import java.sql.Date;

@Entity
@Table(name = "UAA_USER")
@Data
public class UaaUser {

    @Id
    @Column(name = "USER_KEY", nullable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userKey;

    @Column(name = "COMPANY_KEY", nullable = false)
    private Long companyKey;

    @Column(name = "DEPARTMENT_KEY", nullable = false)
    private Long departmentKey;

    @Column(name = "LOGIN_ACCOUNT", nullable = false, length = 24)
    private String loginAccount;

    @Column(name = "USER_NAME", nullable = false)
    private String userName;

    @Column(name = "STATUS")
    private Integer status;

    @Column(name = "USER_TYPE")
    private Integer userType;

    @Column(name = "DEPARTMENT_NAME", length = 128)
    private String departmentName;

    @Column(name = "EMAIL", length = 256)
    private String email;

    @Column(name = "TEL1", length = 4)
    private String tel1;

    @Column(name = "TEL2", length = 12)
    private String tel2;

    @Column(name = "TEL3", length = 6)
    private String tel3;

    @Column(name = "FAX1", length = 4)
    private String fax1;

    @Column(name = "FAX2", length = 12)
    private String fax2;

    @Column(name = "MOBILE", length = 15)
    private String mobile;

    @Column(name = "TX_RIGHT")
    private Integer txRight;

    @Column(name = "REFERENCE_NO", length = 8)
    private String referenceNo;

    @Column(name = "CERT_RIGHT")
    private Integer certRight;

    @Column(name = "MASTER_CERT", length = 64)
    private String masterCert;

    @Column(name = "TITLE_NO", length = 1)
    private String titleNo;

    @Column(name = "START_EFFECTIVE_DATE")
    private Date startEffectiveDate;

    @Column(name = "END_EFFECTIVE_DATE")
    private Date endEffectiveDate;

    @Column(name = "PWD_EXPIRE_DAYS")
    private Integer pwdExpireDays;

    @Column(name = "OWN_TRANSFER_ACNT", length = 1)
    private String ownTransferAcnt;

    @Column(name = "OWN_QUERY_ACNT", length = 1)
    private String ownQueryAcnt;
}