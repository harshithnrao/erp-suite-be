package com.ahgg.erp.fin.dto;

import lombok.Data;

import java.time.LocalDateTime;
@Data
public class InvoiceDto {

    private Long id;
    private Long orderId;
    private String orderName;
    private String status;
    private LocalDateTime invoiceDate;
    private Double taxAmount;
    private Double totalAmount;
    private LocalDateTime validFrom;
    private LocalDateTime validTill;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private String createdBy;
    private String modifiedBy;
    private LocalDateTime deletedAt;
    private Integer version;
}
