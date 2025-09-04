package com.ahgg.erp.crm.service;

import com.ahgg.erp.crm.dao.LeadDao;
import com.ahgg.erp.crm.dao.CustomerDao;
import com.ahgg.erp.crm.dto.LeadDto;
import com.ahgg.erp.crm.model.*;
import jakarta.transaction.Transactional;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class LeadService {

    @Autowired
    private LeadDao leadDao;

    @Autowired
    private CustomerDao customerDao;

    @Autowired
    private LeadFollowUpService leadFollowUpService;

    @Autowired
    private FeedbackService feedbackService;

    public ResponseEntity<LeadDto> createLead(LeadDto dto) {
        Lead lead = new Lead();
        try {
            Customer customer = customerDao.findByIdAndDeletedAtIsNull(dto.getCustomerId())
                    .orElseThrow(RuntimeException::new);
            lead.setCustomer(customer);
        } catch (Exception e) {
            System.out.println("Customer not found or soft deleted: " + dto.getCustomerId());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        BeanUtils.copyProperties(dto, lead, "id", "customer");
        Lead createdLead = leadDao.save(lead);
        System.out.println("Created Lead: " + createdLead);
        return ResponseEntity.status(HttpStatus.CREATED).body(convertToDto(createdLead));
    }

    public ResponseEntity<List<LeadDto>> readAllLeads() {
        List<Lead> leads = leadDao.findByDeletedAtIsNull();
        List<LeadDto> dtos = leads.stream().map(this::convertToDto).collect(Collectors.toList());
        System.out.println("Leads : " + dtos);
        return ResponseEntity.status(HttpStatus.OK).body(dtos);
    }

    public ResponseEntity<LeadDto> readLead(Long id) {
        try {
            Lead lead = leadDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(RuntimeException::new);
            System.out.println("Lead : " + lead);
            return ResponseEntity.status(HttpStatus.OK).body(convertToDto(lead));
        } catch (RuntimeException e) {
            System.out.println("Lead not found for Id: " + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    public ResponseEntity<LeadDto> updateLead(Long id, LeadDto dto) {
        try {
            Lead lead = leadDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(RuntimeException::new);
            BeanUtils.copyProperties(dto, lead, "id", "createdBy", "createdAt");
            Lead updatedLead = leadDao.save(lead);
            System.out.println("Updated Lead : " + updatedLead);
            return ResponseEntity.status(HttpStatus.OK).body(convertToDto(updatedLead));
        } catch (RuntimeException e) {
            System.out.println("Lead not found for Id: " + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
    public Long getCountOfAllLeads() {
        return leadDao.countAllLeads();
    }


    @Transactional
    public ResponseEntity<LeadDto> softDeleteLead(Long id) {
        try {
            Lead lead = leadDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(RuntimeException::new);
            lead.setDeletedAt(LocalDateTime.now());
            Lead deletedLead = leadDao.save(lead);
            System.out.println("SoftDeleted Lead : " + deletedLead);

            List<LeadFollowUp> leadFollowUps = leadFollowUpService.readLeadFollowUpsByLeadId(id);
            leadFollowUps.forEach(leadFollowUp -> leadFollowUpService.softDeleteLeadFollowUp(leadFollowUp.getId()));

            List<Feedback> feedbacks = feedbackService.readAllFeedbacksByLeadId(id);
            feedbacks.forEach(feedback -> feedbackService.softDeleteFeedback(feedback.getId()));

            return ResponseEntity.status(HttpStatus.OK).body(convertToDto(deletedLead));
        } catch (RuntimeException e) {
            System.out.println("Lead not found for Id: " + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    private LeadDto convertToDto(Lead lead) {
        LeadDto dto = new LeadDto();
        dto.setId(lead.getId());
        dto.setName(lead.getName());
        dto.setCustomerId(lead.getCustomer().getId());
        dto.setCustomerName(lead.getCustomer().getName());
        dto.setSource(lead.getSource());
        dto.setStatus(lead.getStatus());
        dto.setAssignedTo(lead.getAssignedTo());
        dto.setValidFrom(lead.getValidFrom());
        dto.setValidTill(lead.getValidTill());
        dto.setCreatedAt(lead.getCreatedAt());
        dto.setUpdatedAt(lead.getUpdatedAt());
        dto.setCreatedBy(lead.getCreatedBy());
        dto.setModifiedBy(lead.getModifiedBy());
        dto.setDeletedAt(lead.getDeletedAt());
        dto.setVersion(lead.getVersion());
        return dto;
    }

    public List<Lead> getAllLeadsByCustomerId(Long id) {
        return leadDao.findByCustomerIdAndDeletedAtIsNull(id);
    }
}
