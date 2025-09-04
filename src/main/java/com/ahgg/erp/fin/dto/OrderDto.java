package com.ahgg.erp.fin.dto;

import lombok.Data;

import java.time.LocalDateTime;
@Data
public class OrderDto {
    private Long id;
    private LocalDateTime orderDate;
    private Long customerId;
    private String customerName;
    private Double proposedAmount;
    private String item;
    private String itemCount;
    private LocalDateTime validFrom;
    private LocalDateTime validTill;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private LocalDateTime deletedAt;
    private String createdBy;
    private String modifiedBy;
    private Integer version;
}
