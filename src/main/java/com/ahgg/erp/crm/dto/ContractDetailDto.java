package com.ahgg.erp.crm.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ContractDetailDto {

    private Long id;
    private Long contractId;
    private String contractTitle;
    private String additionalDataKey;
    private String additionalDataValue;
    private LocalDateTime validFrom;
    private LocalDateTime validTill;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private LocalDateTime deletedAt;
    private String createdBy;
    private String modifiedBy;
    private Integer version;
}
