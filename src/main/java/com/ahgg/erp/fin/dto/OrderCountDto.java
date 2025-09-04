package com.ahgg.erp.fin.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class OrderCountDto {
    private String description;
    private Long totalOrders;
}
