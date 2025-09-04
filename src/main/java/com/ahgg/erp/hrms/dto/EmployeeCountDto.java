package com.ahgg.erp.hrms.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class EmployeeCountDto {
    private String description;
    private Long totalEmployees;
}
