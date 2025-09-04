package com.ahgg.erp.hrms.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class RecruitmentDto {
    private Long id;
    private String positionTitle;
    private Long departmentId;
    private String departmentName;
    private LocalDateTime datePosted;
    private String status;
    private LocalDateTime validFrom;
    private LocalDateTime validTill;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private String createdBy;
    private String modifiedBy;
    private LocalDateTime deletedAt;
    private Integer version;
}
