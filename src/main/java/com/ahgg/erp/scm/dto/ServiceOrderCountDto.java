package com.ahgg.erp.scm.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ServiceOrderCountDto {
    private String description;
    private Long totalServiceOrders;
}
