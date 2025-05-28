package org.example.complaintportal.payload;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.example.complaintportal.enums.Block;
import org.example.complaintportal.enums.Category;
import org.example.complaintportal.enums.Status;
import org.example.complaintportal.model.Complaint;
import org.example.complaintportal.model.User;

import java.time.LocalDateTime;

public class ComplaintResponse {
    @NotNull
    private Long id;

    @NotNull
    private Category category;

    @NotBlank
    private String complaintDescription;

    @NotNull
    private Block block;


    @NotNull
    @Min(1)
    @Max(10)
    private Integer roomNo;

    @NotNull
    private String emailId;

    @NotNull
    private Status status;

    private String feedback;

    @Min(1)
    @Max(5)
    private Integer rating;

    private LocalDateTime createdAt;

    private LocalDateTime resolvedAt;

    public ComplaintResponse() {}

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public String getComplaintDescription() {
        return complaintDescription;
    }

    public void setComplaintDescription(String complaintDescription) {

        this.complaintDescription = complaintDescription;
    }

    public Block getBlock() {
        return block;

    }

    public void setBlock(Block block) {
        this.block = block;
    }


    public Integer getRoomNo() {
        return roomNo;
    }

    public void setRoomNo(Integer roomNo) {
        this.roomNo = roomNo;
    }

    public String getEmailId() {
        return emailId;
    }
    public void setEmailId(String emailId) {
        this.emailId = emailId;

    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public String getFeedback() {
        return feedback;
    }

    public void setFeedback(String feedback) {
        this.feedback = feedback;
    }

    public Integer getRating() {
        return rating;
    }

    public void setRating(Integer rating) {
        this.rating = rating;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getResolvedAt() {
        return resolvedAt;
    }

    public void setResolvedAt(LocalDateTime resolvedAt) {
        this.resolvedAt = resolvedAt;
    }

}
