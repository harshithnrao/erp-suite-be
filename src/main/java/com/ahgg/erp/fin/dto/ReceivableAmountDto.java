package com.ahgg.erp.fin.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ReceivableAmountDto {
    private String description;
    private Double totalReceivableAmount;
}
