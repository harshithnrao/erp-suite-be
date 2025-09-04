package com.ahgg.erp.scm.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class LogisticDetailDto {

    private Long id;
    private Long logisticId;
    private String logisticItemCode;
    private String additionalDataKey;
    private String additionalDataValue;
    private LocalDateTime validFrom;
    private LocalDateTime validTill;
    private String createdBy;
    private String modifiedBy;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private LocalDateTime deletedAt;
    private Integer version;

}

