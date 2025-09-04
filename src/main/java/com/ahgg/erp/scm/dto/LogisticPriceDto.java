package com.ahgg.erp.scm.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class LogisticPriceDto {
    private String description;
    private Double totalPrice;
}
