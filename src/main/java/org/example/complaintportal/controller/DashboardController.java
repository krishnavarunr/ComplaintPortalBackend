package org.example.complaintportal.controller;

import jakarta.validation.Valid;
import org.example.complaintportal.enums.Status;
import org.example.complaintportal.model.Complaint;
import org.example.complaintportal.model.User;
import org.example.complaintportal.payload.*;
import org.example.complaintportal.repository.ComplaintRepository;
import org.example.complaintportal.repository.UserRepository;
import org.example.complaintportal.service.ComplaintService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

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
}
