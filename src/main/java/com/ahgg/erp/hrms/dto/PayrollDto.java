package com.ahgg.erp.hrms.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class PayrollDto {
    private Long id;
    private Long employeeId;
    private String employeeName;
    private LocalDateTime payDate;
    private Double grossPay;
    private Double netPay;
    private Double deductions;
    private LocalDateTime validFrom;
    private LocalDateTime validTill;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private String createdBy;
    private String modifiedBy;
    private LocalDateTime deletedAt;
    private Integer version;
}
