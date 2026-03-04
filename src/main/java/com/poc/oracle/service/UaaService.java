package com.poc.oracle.service;

import com.poc.oracle.entity.Uaa;
import com.poc.oracle.repo.UaaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UaaService {
    
    private final UaaRepository uaaRepository;

    public List<Uaa> getData(Integer userKey, Integer deptKey, String apId, String taskId) {
        List<Uaa> results = uaaRepository.queryBySql(userKey, deptKey, apId, taskId);
        return results;
    }
}
