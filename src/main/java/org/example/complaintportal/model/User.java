package org.example.complaintportal.model;


import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import java.util.List;

@Entity
@Table(name = "USERS", schema = "PUBLIC")
public class User {
        @Id
        @Email
        @Size(max = 50)
        private String emailId;

        @NotBlank
        @Size(max = 50)
        private String password;

        @NotBlank
        @Size(max = 50)
        private String name;

        @OneToMany(mappedBy = "user") //user is the name of the field in Complaint Entity that owns the relationship
        @JsonManagedReference
        //this is optional but useful
        private List<Complaint> complaints;

        public User() {}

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
