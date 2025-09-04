package com.ahgg.erp.fin.dto;

import com.ahgg.erp.hrms.model.Employee;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class AuditScheduleDto {
    private Long id;
    private LocalDateTime auditDate;
    private String auditType;
    private Long employeeId;
    private String employeeName;
    private String fromAccount;
    private String toAccount;
    private String outcome;
    private String remarks;
    private LocalDateTime validFrom;
    private LocalDateTime validTill;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private String createdBy;
    private String modifiedBy;
    private LocalDateTime deletedAt;
    private Integer version;
}
