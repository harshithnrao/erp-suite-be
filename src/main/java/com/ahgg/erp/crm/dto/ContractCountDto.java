package com.ahgg.erp.crm.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ContractCountDto {
    private String description;
    private Long totalContracts;
}
