package com.ahgg.erp.hrms.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class DepartmentCountDto {
    private String description;
    private Long totalDepartments;
}
