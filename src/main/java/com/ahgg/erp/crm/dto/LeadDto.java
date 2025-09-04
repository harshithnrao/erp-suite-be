package com.ahgg.erp.crm.dto;

import lombok.Data;

import java.time.LocalDateTime;
@Data
public class LeadDto {

    private Long id;
    private Long customerId;
    private String customerName;
    private String name;
    private String source;
    private String status;
    private String assignedTo;
    private LocalDateTime validFrom;
    private LocalDateTime validTill;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private LocalDateTime deletedAt;
    private String createdBy;
    private String modifiedBy;
    private Integer version;

}
