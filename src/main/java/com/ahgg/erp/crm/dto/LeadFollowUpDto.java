package com.ahgg.erp.crm.dto;

import jakarta.persistence.Column;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class LeadFollowUpDto {

    private Long id;
    private Long LeadId;
    private String leadName;
    private String visitedBy;
    private String visitedTo;
    private LocalDateTime visitDate;
    private String reasonForVisit;
    private LocalDateTime nextFollowUp;
    private LocalDateTime validFrom;
    private LocalDateTime validTill;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private LocalDateTime deletedAt;
    private String createdBy;
    private String modifiedBy;
    private Integer version;
}
