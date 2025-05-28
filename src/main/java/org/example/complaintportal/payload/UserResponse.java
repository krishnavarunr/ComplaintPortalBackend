package org.example.complaintportal.payload;

import org.example.complaintportal.model.Complaint;
import org.example.complaintportal.model.User;

import java.util.List;

public class UserResponse {
    private String emailId;
    private String name;


    public String getEmailId() {
        return emailId;
    }
    public void setEmailId(String emailId) {
        this.emailId = emailId;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
}
