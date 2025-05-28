package org.example.complaintportal.controller;


import jakarta.validation.Valid;
import org.example.complaintportal.model.Complaint;
import org.example.complaintportal.model.User;
import org.example.complaintportal.payload.*;
import org.example.complaintportal.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/api")
public class UserController {

    @Autowired
    private UserRepository userRepository;

    @GetMapping("/user/{email_id}")
    //TODO: this should only work if user authenticated
    public ResponseEntity<?> getUserDetailsById(@PathVariable String email_id) {
        Optional<User> userOptional = userRepository.findById(email_id);

        if(userOptional.isEmpty()){
            return new ResponseEntity<>(new ApiResponse(false, "No users found"), HttpStatus.NOT_FOUND);
        }

        User user = userOptional.get();
        UserResponse userResponse = new UserResponse();
        userResponse.setEmailId(user.getEmailId());
        userResponse.setName(user.getName());

        return ResponseEntity.ok(userResponse);

    }

}
