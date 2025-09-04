package com.ahgg.erp.crm.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class CustomerDetailDto {

    private Long id;
    private Long customerId;
    private String customerName;
    private String additionalDataKey;
    private String additionalDataValue;
    private LocalDateTime validFrom;
    private LocalDateTime validTill;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private LocalDateTime deletedAt;
    private String createdBy;
    private String modifiedBy;
    private Integer version;
}












