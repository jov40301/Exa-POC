package com.poc.oracle.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Table;
import lombok.Data;


@Table(name = "UAA_ROLE_USER")
@Data
public class UaaRoleUser {

    @Column(name = "ROLE_KEY", nullable = false)
    private Long roleKey;

    @Column(name = "USER_KEY", nullable = false)
    private Long userKey;
}