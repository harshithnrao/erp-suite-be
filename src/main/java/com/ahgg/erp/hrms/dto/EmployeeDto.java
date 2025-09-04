package com.ahgg.erp.hrms.dto;

import com.ahgg.erp.hrms.model.Department;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.Column;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class EmployeeDto {
    private Long id;
    private String name;
    private String email;
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private String password;
    private String phoneNumber;
    private LocalDateTime hireDate;
    private String jobTitle;
    private Long departmentId;
    private String status;
    private LocalDateTime validFrom;
    private LocalDateTime validTill;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private LocalDateTime deletedAt;
    private Integer version;
    private String createdBy;
    private String modifiedBy;
}

