package com.ahgg.erp.scm.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class LogisticDto {
    private Long id;
    private Long vendorId;
    private String vendorName;
    private Long distributionCenterId;
    private String distributionCenterName;
    private String itemCode;
    private String fromLocation;
    private Double price;
    private LocalDateTime validFrom;
    private LocalDateTime validTill;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private String createdBy;
    private String modifiedBy;
    private LocalDateTime deletedAt;
    private Integer version;
}
