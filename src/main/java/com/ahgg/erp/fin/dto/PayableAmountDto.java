package com.ahgg.erp.fin.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class PayableAmountDto {
    private String description;
    private Double totalPayableAmount;
}
