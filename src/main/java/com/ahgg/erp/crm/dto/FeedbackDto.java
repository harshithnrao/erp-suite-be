package com.ahgg.erp.crm.dto;

import com.ahgg.erp.crm.model.Lead;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class FeedbackDto {

    private Long id;
    private Long leadId;
    private String leadName;
    private Integer rating;
    private String comment;
    private LocalDateTime validFrom;
    private LocalDateTime validTill;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private LocalDateTime deletedAt;
    private String createdBy;
    private String modifiedBy;
    private Integer version;

}
