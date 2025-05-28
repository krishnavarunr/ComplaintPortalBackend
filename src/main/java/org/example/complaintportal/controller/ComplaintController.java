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

import java.util.List;
import java.util.Optional;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/api")
public class ComplaintController {


    @Autowired
    private ComplaintRepository complaintRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ComplaintService complaintService;


    @PostMapping("/complaint")
    public ResponseEntity<?> createComplaint(@RequestBody @Valid ComplaintCreateRequest complaintCreateRequest) {

        Optional<User> userOptional = userRepository.findById(complaintCreateRequest.getEmailId());
        if(userOptional.isEmpty()) {
            return new ResponseEntity<>(new ApiResponse(false, "User not found"), HttpStatus.NOT_FOUND);
        }

        User user = userOptional.get();

        Complaint complaint = new Complaint();
        complaint.setCategory(complaintCreateRequest.getCategory());
        complaint.setComplaintDescription(complaintCreateRequest.getComplaintDescription());
        complaint.setBlock(complaintCreateRequest.getBlock());
        complaint.setRoomNo(complaintCreateRequest.getRoomNo());
        complaint.setUser(user);


        complaintRepository.save(complaint);
        return new ResponseEntity<>(new ApiResponse(true, "Complaint Created"), HttpStatus.CREATED);
    }


    @DeleteMapping("/complaint/{id}")
    public ResponseEntity<?> deleteComplaintById(@PathVariable Long id) {

        if (!complaintRepository.existsById(id)) {
            return new ResponseEntity<>(new ApiResponse(false, "Complaint not found"), HttpStatus.NOT_FOUND);
        }
        complaintRepository.deleteById(id);
        return new ResponseEntity<>(new ApiResponse(true, "Complaint deleted successfully"), HttpStatus.OK);
    }


    @PatchMapping("/complaint/{id}")
    public ResponseEntity<?> updateComplaintById(@PathVariable Long id, @RequestBody @Valid ComplaintUpdateRequest data) {
        Optional<Complaint> complaintOptional = complaintRepository.findById(id);
        if (complaintOptional.isEmpty()) {
            return new ResponseEntity<>(new ApiResponse(false, "Complaint not found"), HttpStatus.NOT_FOUND);
        }


        Complaint complaint = complaintOptional.get();
        System.out.println(complaint);
        System.out.println(complaint.getId());
        System.out.println(data);

        if(data.getCategory()!=null) complaint.setCategory(data.getCategory());
        if (data.getComplaintDescription() != null) complaint.setComplaintDescription(data.getComplaintDescription());
        if (data.getBlock() != null) complaint.setBlock(data.getBlock());
        if (data.getRoomNo() != null) complaint.setRoomNo(data.getRoomNo());
        if (data.getStatus() != null) complaint.setStatus(data.getStatus());
        if (data.getFeedback() != null) complaint.setFeedback(data.getFeedback());
        if (data.getRating() != null) complaint.setRating(data.getRating());
        if (data.getResolvedAt() != null) complaint.setResolvedAt(data.getResolvedAt());

        complaintRepository.save(complaint);

        return new ResponseEntity<>(new ApiResponse(true, "Complaint updated successfully"), HttpStatus.OK);
    }

    @GetMapping("/complaint/{email_id}")
    //TODO: this should only work if user authenticated
    public PagedResponse<Complaint> getComplaintsByUserId(@PathVariable String email_id,
                                                          @RequestParam(value = "page", defaultValue = "0") int page) {

        return complaintService.getComplaintsByUserId(page, email_id);
    }

//    GetMapping("/complaint/{email_id}")
//    //TODO: this should only work if user authenticated
//    public ResponseEntity<?> getComplaintsByUserId(@PathVariable String email_id) {
//        List<Complaint> complaints = complaintRepository.findAllByUserEmailId(email_id);
//
//        if(complaints.isEmpty()){
//            return new ResponseEntity<>(new ApiResponse(false, "No complaints found"), HttpStatus.NOT_FOUND);
//        }
//
//        return ResponseEntity.ok(complaints);
//    }

    @PostMapping("/complaint/search")
    public PagedResponse<Complaint> searchComplaintsByUserId(@RequestBody @Valid SearchComplaintsRequest data,
                                                             @RequestParam(value = "page", defaultValue = "0") int page){


        String query = data.getQuery().toLowerCase();
        String emailId = data.getEmailId();

        return complaintService.searchComplaintsByUserId(page, emailId, query);
    }

//    @PostMapping("/complaint/search")
//    public ResponseEntity<?> searchComplaintsByUserId(@RequestBody @Valid SearchComplaintsRequest data){
//
//        List<Complaint> complaints = complaintRepository.findAllByUserEmailId(data.getEmailId());
//
//
//        if(complaints.isEmpty()){
//            return new ResponseEntity<>(new ApiResponse(false, "No complaints found"), HttpStatus.NOT_FOUND);
//        }
//
//        String query = data.getQuery().toLowerCase();
//        List<Complaint> resultComplaints = complaints.stream()
//                .filter( c ->
//                        c.getCategory().name().toLowerCase().contains(query)||
//                                c.getComplaintDescription().toLowerCase().contains(query) ||
//                                c.getStatus().name().toLowerCase().contains(query) ||
//                                c.getBlock().name().toLowerCase().contains(query) ||
//                                String.valueOf(c.getRoomNo()).contains(query)
//                ).toList();
//
//        return ResponseEntity.ok(resultComplaints);
//    }


    @GetMapping("/fetchAllComplaints")
    //TODO: this should only work if manager authenticated
    public PagedResponse<ComplaintResponse> fetchAllComplaints(
            @RequestParam(value = "page", defaultValue = "0") int page
    ) {
        return complaintService.fetchAllComplaints(page);
    }
//    @GetMapping("/fetchAllComplaints")
//    //TODO: this should only work if manager authenticated
//    public ResponseEntity<?> fetchAllComplaints() {
//
//        List<Complaint> complaints = complaintRepository.findAll();
//
//
//        if(complaints.isEmpty()){
//            return new ResponseEntity<>(new ApiResponse(false, "No complaints found"), HttpStatus.NOT_FOUND);
//        }
//
//        List<ComplaintResponse> resultComplaints = complaints.stream()
//                .map(c -> {
//                                ComplaintResponse complaintResponse = new ComplaintResponse();
//                                complaintResponse.setId(c.getId());
//                                complaintResponse.setCategory(c.getCategory());
//                                complaintResponse.setComplaintDescription(c.getComplaintDescription());
//                                complaintResponse.setBlock(c.getBlock());
//                                complaintResponse.setRoomNo(c.getRoomNo());
//                                complaintResponse.setStatus(c.getStatus());
//                                complaintResponse.setCreatedAt(c.getCreatedAt());
//                                complaintResponse.setResolvedAt(c.getResolvedAt());
//
//                                complaintResponse.setEmailId(c.getUser().getEmailId());
//
//                                complaintResponse.setFeedback(c.getFeedback());
//                                complaintResponse.setRating(c.getRating());
//
//                                return complaintResponse;
//                }).toList();
//
//        return ResponseEntity.ok(resultComplaints);
//    }

    @PostMapping("/complaint/searchAll")
    public PagedResponse<ComplaintResponse>  searchAllComplaints(@RequestBody @Valid SearchComplaintsRequest data,
                                                                 @RequestParam(value = "page", defaultValue = "0") int page){
        String query = data.getQuery().toLowerCase();
        return complaintService.searchAllComplaints(page, query);
    }


//    @PostMapping("/complaint/searchAll")
//    public ResponseEntity<?> searchAllComplaints(@RequestBody @Valid SearchComplaintsRequest data){
//
//        List<Complaint> complaints = complaintRepository.findAll();
//
//
//        if(complaints.isEmpty()){
//            return new ResponseEntity<>(new ApiResponse(false, "No complaints found"), HttpStatus.NOT_FOUND);
//        }
//
//
//        String query = data.getQuery().toLowerCase();
//
//
//
//        List<ComplaintResponse> resultComplaints = complaints.stream()
//                .filter(c ->
//                        c.getCategory().name().toLowerCase().contains(query.toLowerCase()) ||
//                                c.getComplaintDescription().toLowerCase().contains(query.toLowerCase()) ||
//                                c.getStatus().name().toLowerCase().contains(query.toLowerCase()) ||
//                                c.getBlock().name().toLowerCase().contains(query.toLowerCase()) ||
//                                String.valueOf(c.getRoomNo()).contains(query))
//                .map( c -> {
//                    ComplaintResponse complaintResponse = new ComplaintResponse();
//                    complaintResponse.setId(c.getId());
//                    complaintResponse.setCategory(c.getCategory());
//                    complaintResponse.setComplaintDescription(c.getComplaintDescription());
//                    complaintResponse.setBlock(c.getBlock());
//                    complaintResponse.setRoomNo(c.getRoomNo());
//                    complaintResponse.setStatus(c.getStatus());
//                    complaintResponse.setCreatedAt(c.getCreatedAt());
//                    complaintResponse.setResolvedAt(c.getResolvedAt());
//
//                    complaintResponse.setEmailId(c.getUser().getEmailId());
//                    complaintResponse.setFeedback(c.getFeedback());
//                    complaintResponse.setRating(c.getRating());
//
//                    return complaintResponse;
//
//
//                }).toList();
//
//        return ResponseEntity.ok(resultComplaints);
//    }




    //The long way to get all complaints
//    @PostMapping("/user/search")
//    public List<ComplaintResponse> searchAllComplaints(@RequestBody @Valid SearchUsersRequest data){
//
//        List<User> users = userRepository.findAll();
//
//
//        if(users.isEmpty()){
//            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
//            // can change how error is thrown
//        }
//
//
//        String query = data.getQuery().toLowerCase();
//
//        List<ComplaintResponse> resultComplaints = users.stream()
//                .flatMap( user -> {
//
//                    List<Complaint> complaints = user.getComplaints();
//                    String emailId = user.getEmailId();
//
//                    return complaints.stream()
//                            .filter(c -> c.getCategory().name().toLowerCase().contains(query.toLowerCase()) ||
//                                    c.getComplaintDescription().toLowerCase().contains(query.toLowerCase()) ||
//                                    c.getStatus().name().toLowerCase().contains(query.toLowerCase()) ||
//                                    c.getBlock().name().toLowerCase().contains(query.toLowerCase()) ||
//                                    String.valueOf(c.getRoomNo()).contains(query))
//                            .map( c -> {
//                                ComplaintResponse complaintResponse = new ComplaintResponse();
//                                complaintResponse.setId(c.getId());
//                                complaintResponse.setCategory(c.getCategory());
//                                complaintResponse.setComplaintDescription(c.getComplaintDescription());
//                                complaintResponse.setBlock(c.getBlock());
//                                complaintResponse.setRoomNo(c.getRoomNo());
//                                complaintResponse.setCreatedAt(c.getCreatedAt());
//                                complaintResponse.setResolvedAt(c.getResolvedAt());
//
//                                complaintResponse.setEmailId(emailId);
//                                complaintResponse.setFeedback(c.getFeedback());
//                                complaintResponse.setRating(c.getRating());
//
//                                return complaintResponse;
//
//                            });
//
//                }).toList();
//
//        return resultComplaints;
//    }


}
