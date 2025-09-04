package com.ahgg.erp.fin.dto;

import lombok.Data;

import java.time.LocalDateTime;
@Data
public class ARTransactionDto {
    private Long id;
    private Long arAccountId;
    private String fromAccount;
    private String toAccount;
    private Long orderId;
    private LocalDateTime transactionDate;
    private Double totalAmount;
    private Double pendingAmount;
    private String description;
    private String transactionType;
    private String format;
    private LocalDateTime validFrom;
    private LocalDateTime validTill;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private String createdBy;
    private String modifiedBy;
    private LocalDateTime deletedAt;
    private Integer version;
}
