package com.ahgg.erp.hrms.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class EmployeeLoginDto {
    private String email;
    private String password;
}
