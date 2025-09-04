package com.ahgg.erp.scm.dto;

import lombok.Data;

import java.time.LocalDateTime;
import java.time.LocalDateTime;

@Data
public class ItemDto {

    private Long id;
    private String categoryCode;
    private String categoryName;
    private String name;
    private String code;
    private String description;
    private Double price;
    private LocalDateTime validFrom;
    private LocalDateTime validTill;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private LocalDateTime deletedAt;
    private Integer version;
    private String createdBy;
    private String modifiedBy;



}









