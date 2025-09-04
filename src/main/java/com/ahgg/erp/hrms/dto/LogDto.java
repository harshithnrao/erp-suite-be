package com.ahgg.erp.hrms.dto;

import com.ahgg.erp.hrms.model.Employee;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class LogDto {

    private Long id;
    private Long employeeId;
    private String employeeName;
    private String title;
    private String task;
    private String description;
    private LocalDateTime validFrom;
    private LocalDateTime validTill;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private String createdBy;
    private String modifiedBy;
    private LocalDateTime deletedAt;
    private Integer version;
}
