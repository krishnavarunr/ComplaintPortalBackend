package org.example.complaintportal.payload;

import org.example.complaintportal.model.Complaint;
import org.example.complaintportal.model.User;

import java.util.List;

public class UserResponse {
    private String emailId;
    private String name;
    private List<Complaint> complaints;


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


    public List<Complaint> getComplaints() {
        return complaints;
    }

    public void setComplaints(List<Complaint> complaints) {
        this.complaints = complaints;
    }
}
