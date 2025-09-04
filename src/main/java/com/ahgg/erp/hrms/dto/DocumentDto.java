package com.ahgg.erp.hrms.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class DocumentDto {
    private Long id;
    private Long employeeId;
    private String employeeName;
    private String documentType;
    private String documentNumber;
    private LocalDateTime issueDate;
    private LocalDateTime expiryDate;
    private String filePath;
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
