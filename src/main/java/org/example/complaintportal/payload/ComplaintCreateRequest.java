package org.example.complaintportal.payload;

import jakarta.validation.constraints.*;
import org.example.complaintportal.enums.Block;
import org.example.complaintportal.enums.Category;
import org.example.complaintportal.enums.Status;

import java.time.LocalDateTime;

public class ComplaintCreateRequest {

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

    @NotBlank
    @Email
    private String emailId;



    public ComplaintCreateRequest() {}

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

}
