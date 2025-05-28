package org.example.complaintportal.controller;


import jakarta.validation.Valid;
import org.example.complaintportal.model.User;
import org.example.complaintportal.payload.ApiResponse;
import org.example.complaintportal.payload.LoginRequest;
import org.example.complaintportal.payload.SignUpRequest;
import org.example.complaintportal.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    @Autowired
    UserRepository userRepository;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody @Valid LoginRequest loginRequest) {

        Optional<User> userOptional = userRepository.findById(loginRequest.getEmailId());
        if(userOptional.isEmpty()) {
            return new ResponseEntity<>(new ApiResponse(false, "User doesn't exist"), HttpStatus.NOT_FOUND);
        }

        User user = userOptional.get();
        if(!user.getPassword().equals(loginRequest.getPassword())) {
            return new ResponseEntity<>(new ApiResponse(false, "Wrong password"), HttpStatus.UNAUTHORIZED);
        }

        return new ResponseEntity<>(new ApiResponse(true, "Login successful"), HttpStatus.OK);



    }

    @PostMapping("/signup")
    public ResponseEntity<?> createUser(@Valid @RequestBody SignUpRequest signUpRequest) {
        if(userRepository.existsById(signUpRequest.getEmailId())){
            return new ResponseEntity<>(new ApiResponse(false, "Already registered using this email"), HttpStatus.BAD_REQUEST);
        }

        User user = new User();
        user.setEmailId(signUpRequest.getEmailId());
        user.setPassword(signUpRequest.getPassword());
        user.setName(signUpRequest.getName());
        userRepository.save(user);

        return new ResponseEntity<>(new ApiResponse(true, "User registered successfully"), HttpStatus.OK);

    }


}
