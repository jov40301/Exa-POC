package com.poc.oracle.controller;

import com.poc.oracle.bean.QueryRequest;
import com.poc.oracle.bean.QueryResponse;
import com.poc.oracle.service.UaaService;
import com.poc.oracle.entity.Uaa;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/poc")
@RequiredArgsConstructor
public class QueryController {

    private final UaaService uaaService;
    
    @PostMapping("/query")
    public ResponseEntity<?> query(@RequestBody QueryRequest request) {
        try {
            List<Uaa> result = uaaService.getData(request);
            return ResponseEntity.ok().body(
                new QueryResponse("Oracle查詢成功", result)
            );
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new QueryResponse("查詢失敗: " + e.getMessage(), null));
        }
    }

    // @PostMapping("/query")
    // public int query(@RequestBody QueryRequest request) {
    //     try {
    //         List<Uaa> result = uaaService.getData(request);
    //         return result.size();
    //     } catch (Exception e) {
    //         e.printStackTrace();
    //         return -1;
    //     }
    // }
}
