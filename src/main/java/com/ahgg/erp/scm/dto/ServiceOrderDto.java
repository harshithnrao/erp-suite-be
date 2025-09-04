package com.ahgg.erp.scm.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ServiceOrderDto {
    private Long id;
    private String itemCode;
    private Long vendorId;
    private String vendorName;
    private Long serviceOrderTypeId;
    private String serviceOrderTypeName;
    private LocalDateTime orderDate;
    private Double rate;
    private String description;
    private String status;
    private LocalDateTime validFrom;
    private LocalDateTime validTill;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private String createdBy;
    private String modifiedBy;
    private LocalDateTime deletedAt;
    private Integer version;
}

