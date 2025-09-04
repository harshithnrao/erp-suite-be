package com.ahgg.erp.scm.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class PurchaseOrderDetailDto {

    private Long id;
    private Long purchaseOrderId;
    private String purchaseOrderItemCode;
    private String additionalDataKey;
    private String additionalDataValue;
    private LocalDateTime validFrom;
    private LocalDateTime validTill;
    private String createdBy;
    private String modifiedBy;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private LocalDateTime deletedAt;
    private Integer version;

}

