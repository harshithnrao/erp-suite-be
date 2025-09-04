package com.ahgg.erp.fin.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ARAccountDto {
    private Long id;
    private Long customerId;
    private String customerName;
    private String accountNumber;
    private String bankName;
    private String accountType;
    private String ifscCode;
    private String branch;
    private LocalDateTime validFrom;
    private LocalDateTime validTill;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private String createdBy;
    private String modifiedBy;
    private LocalDateTime deletedAt;
    private Integer version;
}
