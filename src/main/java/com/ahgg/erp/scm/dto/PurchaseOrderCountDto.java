package com.ahgg.erp.scm.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class PurchaseOrderCountDto {
    private String description;
    private Long totalPurchaseOrders;
}
