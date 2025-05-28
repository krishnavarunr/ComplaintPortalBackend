package org.example.complaintportal.payload;

import jakarta.validation.constraints.*;

public class LoginRequest {

    @NotBlank
    @Size(max = 50)
    @Email
    private String emailId;

    @NotBlank
    @Size(max = 50)
    private String password;

    public String getEmailId() {
        return emailId;
    }

    public void setEmailId(String emailId) {
        this.emailId = emailId;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

}
