package com.ahgg.erp.hrms.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class LeaveTypeDto {
    private Long id;
    private String name;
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
