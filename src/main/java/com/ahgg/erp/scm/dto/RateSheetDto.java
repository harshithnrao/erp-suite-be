package com.ahgg.erp.scm.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class RateSheetDto {
    private Long id;
    private String itemCode;
    private String zoneCode;
    private Double price;
    private Long customerId;
    private String customerName;
    private LocalDateTime validFrom;
    private LocalDateTime validTill;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private String createdBy;
    private String modifiedBy;
    private LocalDateTime deletedAt;
    private Integer version;
}
