package com.ahgg.erp.hrms.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class AttendanceDto {
    private Long id;
    private Long employeeId;
    private String employeeName;
    private LocalDateTime attendanceDate;
    private String status;
    private LocalDateTime inTime;
    private LocalDateTime outTime;
    private String location;
    private LocalDateTime validFrom;
    private LocalDateTime validTill;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private String createdBy;
    private String modifiedBy;
    private LocalDateTime deletedAt;
    private Integer version;
}
