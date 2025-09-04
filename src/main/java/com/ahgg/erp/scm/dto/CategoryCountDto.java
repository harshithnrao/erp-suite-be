package com.ahgg.erp.scm.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CategoryCountDto {
    private String description;
    private Long totalCategories;
}
