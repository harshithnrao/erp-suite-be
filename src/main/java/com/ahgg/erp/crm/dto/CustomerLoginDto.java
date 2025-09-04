package com.ahgg.erp.crm.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@AllArgsConstructor
@Data
public class CustomerLoginDto {
    private String email;
    private String password;
}
