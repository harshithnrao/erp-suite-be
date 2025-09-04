package com.ahgg.erp.fin.dto;

import lombok.Data;

import java.time.LocalDateTime;
@Data
public class BudgetDto {
    private Long id;
    private String name;
    private String type;
    private Double amount;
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
