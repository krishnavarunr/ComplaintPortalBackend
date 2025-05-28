package org.example.complaintportal.service;

import org.example.complaintportal.model.Complaint;
import org.example.complaintportal.payload.ComplaintResponse;
import org.example.complaintportal.payload.PagedResponse;
import org.example.complaintportal.repository.ComplaintRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
public class ComplaintService {

    @Autowired
    private ComplaintRepository complaintRepository;

    final private int PAGE_SIZE = 10;
    final private String SORT_BY = "createdAt";

    public PagedResponse<Complaint> getComplaintsByUserId(int page, String emailId){
        Pageable pageable = PageRequest.of(page, PAGE_SIZE, Sort.Direction.DESC, SORT_BY);
        Page<Complaint> complaints = complaintRepository.findAllByUserEmailId(emailId, pageable);

        if(complaints.isEmpty()) {
            return new PagedResponse<>(Collections.emptyList(), complaints.getNumber(),
                    complaints.getSize(), complaints.getTotalElements(), complaints.getTotalPages(), complaints.isLast());
        }



        return new PagedResponse<>(
                complaints.getContent(),
                complaints.getNumber(),
                complaints.getSize(),
                complaints.getTotalElements(),
                complaints.getTotalPages(),
                complaints.isLast()
        );
    }

    public PagedResponse<Complaint>  searchComplaintsByUserId(int page, String emailId, String query){

        Pageable pageable = PageRequest.of(page, PAGE_SIZE, Sort.Direction.DESC, SORT_BY);
        Page<Complaint> complaints = complaintRepository.searchComplaintsByUserId(emailId, query, pageable);

        if(complaints.isEmpty()) {
            return new PagedResponse<>(Collections.emptyList(), complaints.getNumber(),
                    complaints.getSize(), complaints.getTotalElements(), complaints.getTotalPages(), complaints.isLast());
        }

        return new PagedResponse<>(
                complaints.getContent(),
                complaints.getNumber(),
                complaints.getSize(),
                complaints.getTotalElements(),
                complaints.getTotalPages(),
                complaints.isLast()
        );
    }

    public PagedResponse<ComplaintResponse> fetchAllComplaints(int page){

        Pageable pageable = PageRequest.of(page, PAGE_SIZE, Sort.Direction.DESC, SORT_BY);
        Page<Complaint> complaints = complaintRepository.findAll(pageable);

        if(complaints.isEmpty()) {
            return new PagedResponse<>(Collections.emptyList(), complaints.getNumber(),
                    complaints.getSize(), complaints.getTotalElements(), complaints.getTotalPages(), complaints.isLast());
        }

        List<ComplaintResponse> complaintResponses = complaints.stream()
                .map(c -> {
                    ComplaintResponse complaintResponse = new ComplaintResponse();
                    complaintResponse.setId(c.getId());
                    complaintResponse.setCategory(c.getCategory());
                    complaintResponse.setComplaintDescription(c.getComplaintDescription());
                    complaintResponse.setBlock(c.getBlock());
                    complaintResponse.setRoomNo(c.getRoomNo());
                    complaintResponse.setStatus(c.getStatus());
                    complaintResponse.setCreatedAt(c.getCreatedAt());
                    complaintResponse.setResolvedAt(c.getResolvedAt());

                    complaintResponse.setEmailId(c.getUser().getEmailId());

                    complaintResponse.setFeedback(c.getFeedback());
                    complaintResponse.setRating(c.getRating());

                    return complaintResponse;
                }).toList();

        return new PagedResponse<>(
                complaintResponses,
                complaints.getNumber(),
                complaints.getSize(),
                complaints.getTotalElements(),
                complaints.getTotalPages(),
                complaints.isLast()
        );
    }

    public PagedResponse<ComplaintResponse>  searchAllComplaints(int page, String query){

        Pageable pageable = PageRequest.of(page, PAGE_SIZE, Sort.Direction.DESC, SORT_BY);
        Page<Complaint> complaints = complaintRepository.searchAllComplaints(query, pageable);

        if(complaints.isEmpty()) {
            return new PagedResponse<>(Collections.emptyList(), complaints.getNumber(),
                    complaints.getSize(), complaints.getTotalElements(), complaints.getTotalPages(), complaints.isLast());
        }

        List<ComplaintResponse> complaintResponses = complaints.stream()
                .map(c -> {
                    ComplaintResponse complaintResponse = new ComplaintResponse();
                    complaintResponse.setId(c.getId());
                    complaintResponse.setCategory(c.getCategory());
                    complaintResponse.setComplaintDescription(c.getComplaintDescription());
                    complaintResponse.setBlock(c.getBlock());
                    complaintResponse.setRoomNo(c.getRoomNo());
                    complaintResponse.setStatus(c.getStatus());
                    complaintResponse.setCreatedAt(c.getCreatedAt());
                    complaintResponse.setResolvedAt(c.getResolvedAt());

                    complaintResponse.setEmailId(c.getUser().getEmailId());

                    complaintResponse.setFeedback(c.getFeedback());
                    complaintResponse.setRating(c.getRating());

                    return complaintResponse;
                }).toList();

        return new PagedResponse<>(
                complaintResponses,
                complaints.getNumber(),
                complaints.getSize(),
                complaints.getTotalElements(),
                complaints.getTotalPages(),
                complaints.isLast()
        );
    }
}
