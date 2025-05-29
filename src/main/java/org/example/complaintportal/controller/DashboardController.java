package org.example.complaintportal.controller;

import org.example.complaintportal.repository.ComplaintRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/api")
public class DashboardController {

    @Autowired
    private ComplaintRepository complaintRepository;

    @GetMapping("/dashboard/category")
    public ResponseEntity<?> getDataByCategory() {
        List<Object[]> results = complaintRepository.countComplaintsByCategory();
        Map<String, Long> categoryCountMap = new HashMap<>();

        for(Object[] result:results){
            String category = result[0].toString();
            Long count = (Long) result[1];

            categoryCountMap.put(category, count);
        }
        return ResponseEntity.ok(categoryCountMap);

    }

    @GetMapping("/dashboard/block")
    public ResponseEntity<?> getDataByBlock() {
        List<Object[]> results = complaintRepository.countComplaintsByBlock();
        Map<String, Long> blockCountMap = new HashMap<>();

        for(Object[] result:results){
            String block = result[0].toString();
            Long count = (Long) result[1];

            blockCountMap.put(block, count);
        }
        return ResponseEntity.ok(blockCountMap);

    }

    @GetMapping("/dashboard/category/resolved")
    public ResponseEntity<?> getAverageResolvedTimeByCategory() {
        List<Object[]> results = complaintRepository.getAverageResolvedTimeByCategory();
        Map<String, BigDecimal> categoryAvgTimeMap = new HashMap<>();

        for(Object[] result:results){
            String category = result[0].toString();
            BigDecimal avg_days = (BigDecimal) result[1];

            categoryAvgTimeMap.put(category, avg_days);
        }
        return ResponseEntity.ok(categoryAvgTimeMap);


    }

    @GetMapping("/dashboard/block/resolved")
    public ResponseEntity<?> getAverageResolvedTimeByBlock() {
        List<Object[]> results = complaintRepository.getAverageResolvedTimeByBlock();
        Map<String, BigDecimal> blockAvgTimeMap = new HashMap<>();

        for(Object[] result:results){
            String block = result[0].toString();
            BigDecimal avg_days = (BigDecimal) result[1];

            blockAvgTimeMap.put(block, avg_days);
        }
        return ResponseEntity.ok(blockAvgTimeMap);


    }
}
