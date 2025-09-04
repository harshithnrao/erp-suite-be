package com.ahgg.erp.crm.service;

import com.ahgg.erp.crm.dao.LeadFollowUpDao;
import com.ahgg.erp.crm.dao.LeadDao;
import com.ahgg.erp.crm.dto.LeadFollowUpDto;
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
public class LeadFollowUpService {

    @Autowired
    private LeadFollowUpDao leadFollowUpDao;

    @Autowired
    private LeadDao leadDao;

    public ResponseEntity<LeadFollowUpDto> createLeadFollowUp(LeadFollowUpDto dto) {
        LeadFollowUp leadFollowUp = new LeadFollowUp();
        try {
            Lead lead = leadDao.findByIdAndDeletedAtIsNull(dto.getLeadId())
                    .orElseThrow(RuntimeException::new);
            leadFollowUp.setLead(lead);
        } catch (Exception e) {
            System.out.println("Lead not found or soft deleted: " + dto.getLeadId());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        BeanUtils.copyProperties(dto, leadFollowUp, "id", "lead");
        LeadFollowUp createdFollowUp = leadFollowUpDao.save(leadFollowUp);
        System.out.println("Created LeadFollowUp: " + createdFollowUp);
        return ResponseEntity.status(HttpStatus.CREATED).body(convertToDto(createdFollowUp));
    }

    public ResponseEntity<List<LeadFollowUpDto>> readAllLeadFollowUps() {
        List<LeadFollowUp> followUps = leadFollowUpDao.findByDeletedAtIsNull();
        List<LeadFollowUpDto> followUpDtos = followUps.stream().map(this::convertToDto).collect(Collectors.toList());
        System.out.println("LeadFollowUps : " + followUpDtos);
        return ResponseEntity.status(HttpStatus.OK).body(followUpDtos);
    }

    public ResponseEntity<LeadFollowUpDto> readLeadFollowUp(Long id) {
        try {
            LeadFollowUp followUp = leadFollowUpDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(RuntimeException::new);
            System.out.println("LeadFollowUp : " + followUp);
            return ResponseEntity.status(HttpStatus.OK).body(convertToDto(followUp));
        } catch (RuntimeException e) {
            System.out.println("Lead Follow-Up not found for Id: " + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    public ResponseEntity<LeadFollowUpDto> updateLeadFollowUp(Long id, LeadFollowUpDto dto) {
        try {
            LeadFollowUp followUp = leadFollowUpDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(RuntimeException::new);
            BeanUtils.copyProperties(dto, followUp, "id", "createdBy", "createdAt");
            LeadFollowUp updatedFollowUp = leadFollowUpDao.save(followUp);
            System.out.println("Updated LeadFollowUp : " + updatedFollowUp);
            return ResponseEntity.status(HttpStatus.OK).body(convertToDto(updatedFollowUp));
        } catch (RuntimeException e) {
            System.out.println("Lead Follow-Up not found for Id: " + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
    public Long getTodayLeadFollowUpCount() {
        return leadFollowUpDao.countTodayLeadFollowUps();
    }


    @Transactional
    public ResponseEntity<LeadFollowUpDto> softDeleteLeadFollowUp(Long id) {
        try {
            LeadFollowUp followUp = leadFollowUpDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(RuntimeException::new);
            followUp.setDeletedAt(LocalDateTime.now());
            LeadFollowUp deletedFollowUp = leadFollowUpDao.save(followUp);
            System.out.println("SoftDeleted LeadFollowUp : " + deletedFollowUp);
            return ResponseEntity.status(HttpStatus.OK).body(convertToDto(deletedFollowUp));
        } catch (RuntimeException e) {
            System.out.println("Lead Follow-Up not found for Id: " + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    private LeadFollowUpDto convertToDto(LeadFollowUp followUp) {
        LeadFollowUpDto dto = new LeadFollowUpDto();
        dto.setId(followUp.getId());
        dto.setLeadId(followUp.getLead().getId());
        dto.setLeadName(followUp.getLead().getName());
        dto.setVisitedBy(followUp.getVisitedBy());
        dto.setVisitedTo(followUp.getVisitedTo());
        dto.setVisitDate(followUp.getVisitDate());
        dto.setReasonForVisit(followUp.getReasonForVisit());
        dto.setNextFollowUp(followUp.getNextFollowUp());
        dto.setValidFrom(followUp.getValidFrom());
        dto.setValidTill(followUp.getValidTill());
        dto.setCreatedAt(followUp.getCreatedAt());
        dto.setUpdatedAt(followUp.getUpdatedAt());
        dto.setCreatedBy(followUp.getCreatedBy());
        dto.setModifiedBy(followUp.getModifiedBy());
        dto.setDeletedAt(followUp.getDeletedAt());
        dto.setVersion(followUp.getVersion());
        return dto;
    }

    public List<LeadFollowUp> readLeadFollowUpsByLeadId(Long id) {
        return leadFollowUpDao.findByLeadIdAndDeletedAtIsNull(id);
    }
}
