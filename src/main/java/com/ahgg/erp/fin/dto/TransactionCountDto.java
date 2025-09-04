package com.ahgg.erp.fin.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class    TransactionCountDto {
    private String description;
    private Long totalTransactions;
}
