package com.ahgg.erp.crm.dto;

import com.ahgg.erp.crm.model.Customer;
import jakarta.persistence.Column;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ProposalDto {

    private Long id;
    private String text;
    private Long customerId;
    private String customerName;
    private Long totalAmount;
    private LocalDateTime proposalDate;
    private String status;
    private String details;
    private LocalDateTime validFrom;
    private LocalDateTime validTill;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private String createdBy;
    private String modifiedBy;
    private LocalDateTime deletedAt;
    private Integer version;


}
