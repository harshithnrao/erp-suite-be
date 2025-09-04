package com.ahgg.erp.scm.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class ServiceOrderDetailDto {

    private Long id;
    private Long serviceOrderId;
    private String additionalDataKey;
    private String additionalDataValue;
    private LocalDateTime validFrom;
    private LocalDateTime validTill;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private String createdBy;
    private String modifiedBy;
    private LocalDateTime deletedAt;
    private Integer version;
}
