package com.ahgg.erp.crm.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ContractAdditionalDetailDto {

    private Long id;
    private Long contractId;
    private String contractTitle;
    private String terms;
    private LocalDateTime startDate;
    private LocalDateTime endDate;
    private LocalDateTime validFrom;
    private LocalDateTime validTill;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private String createdBy;
    private String modifiedBy;
    private LocalDateTime deletedAt;
    private Integer version;


}
