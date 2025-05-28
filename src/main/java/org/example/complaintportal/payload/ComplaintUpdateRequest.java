package org.example.complaintportal.payload;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import org.example.complaintportal.enums.Block;
import org.example.complaintportal.enums.Category;
import org.example.complaintportal.enums.Status;

import java.time.LocalDateTime;

public class ComplaintUpdateRequest {

    private Category category;

    private String complaintDescription;

    private Block block;


    @Min(1)
    @Max(10)
    private Integer roomNo;


    private Status status;

    private String feedback;

    @Min(1)
    @Max(5)
    private Integer rating;

    private LocalDateTime resolvedAt;

    public ComplaintUpdateRequest() {}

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

    public LocalDateTime getResolvedAt() {
        return resolvedAt;
    }

    public void setResolvedAt(LocalDateTime resolvedAt) {
        this.resolvedAt = resolvedAt;
    }



}
