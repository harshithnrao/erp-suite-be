package com.ahgg.erp.scm.dto;

import lombok.Data;

import java.time.LocalDateTime;
import java.time.LocalDateTime;

@Data
public class PurchaseOrderDto {

    private Long id;
    private String itemCode;
    private Integer itemCount;
    private Long vendorId;
    private String vendorName;
    private LocalDateTime orderDate;
    private Double rate;
    private String description;
    private String status;
    private LocalDateTime validFrom;
    private LocalDateTime validTill;
    private String createdBy;
    private String modifiedBy;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private LocalDateTime deletedAt;
    private Integer version;
}

