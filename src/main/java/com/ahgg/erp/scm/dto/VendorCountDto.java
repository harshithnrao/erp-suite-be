package com.ahgg.erp.scm.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class VendorCountDto {
    private String description;
    private Long totalVendors;
}
