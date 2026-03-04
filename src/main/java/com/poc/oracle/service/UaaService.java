package com.poc.oracle.service;

import com.poc.oracle.bean.QueryRequest;
import com.poc.oracle.entity.Uaa;
import com.poc.oracle.repo.UaaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UaaService {
    
    private final UaaRepository uaaRepository;

    public List<Uaa> getData(QueryRequest request) {
        List<Uaa> results = uaaRepository.queryBySql(request.getUserKey(), request.getDeptKey(), request.getApId(), request.getTaskId());
        return results;
    }
}
