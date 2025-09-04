package com.ahgg.erp.fin.dto;

import com.ahgg.erp.fin.model.APAccount;
import com.ahgg.erp.scm.model.PurchaseOrder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class APPOTransactionDto {
    private Long id;
    private String fromAccount;
    private Long apAccountId;
    private String toAccount;
    private Long purchaseOrderId;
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
