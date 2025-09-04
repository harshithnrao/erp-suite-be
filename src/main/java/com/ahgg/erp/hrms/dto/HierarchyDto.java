package com.ahgg.erp.hrms.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class HierarchyDto {
    private Long id;
    private String positionName;
    private String seniorPositionName;
    private Double basePay;
    private LocalDateTime validFrom;
    private LocalDateTime validTill;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private String createdBy;
    private String modifiedBy;
    private LocalDateTime deletedAt;
    private Integer version;
}
