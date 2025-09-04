package com.ahgg.erp.crm.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ContractDto {

    private Long id;
    private String title;
    private Long customerId;
    private String customerName;
    private Double totalAmount;
    private LocalDateTime contractDate;
    private String status;
    private String details;
    private LocalDateTime validFrom;
    private LocalDateTime validTill;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private String createdBy;
    private String modifiedBy;
    private LocalDateTime deletedAt;
    private Integer version;
}
