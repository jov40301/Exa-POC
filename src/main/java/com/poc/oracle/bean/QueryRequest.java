package com.poc.oracle.bean;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class QueryRequest {
    @JsonProperty("USER_KEY")
    private Integer userKey;

    @JsonProperty("DEPT_KEY")
    private Integer deptKey;

    @JsonProperty("AP_ID")
    private String apId;

    @JsonProperty("TASK_ID")
    private String taskId;

    private String dbType;
}