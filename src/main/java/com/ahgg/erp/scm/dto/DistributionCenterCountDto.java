package com.ahgg.erp.scm.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class DistributionCenterCountDto {
    private String description;
    private Long totalDistributionCenters;
}
