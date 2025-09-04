package com.ahgg.erp.crm.service;

import com.ahgg.erp.crm.dao.FeedbackDao;
import com.ahgg.erp.crm.dao.LeadDao;
import com.ahgg.erp.crm.dto.FeedbackDto;
import com.ahgg.erp.crm.model.Feedback;
import com.ahgg.erp.crm.model.Lead;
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
public class FeedbackService {

    @Autowired
    private FeedbackDao feedbackDao;

    @Autowired
    private LeadDao leadDao;

    public ResponseEntity<FeedbackDto> createFeedback(FeedbackDto dto) {
        Feedback feedback = new Feedback();
        try {
            Lead lead = leadDao.findByIdAndDeletedAtIsNull(dto.getLeadId())
                    .orElseThrow(RuntimeException::new);
            feedback.setLead(lead);
        } catch (Exception e) {
            System.out.println("Lead not found or soft deleted: " + dto.getLeadId());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        BeanUtils.copyProperties(dto, feedback, "id", "lead");
        Feedback createdFeedback = feedbackDao.save(feedback);
        System.out.println("Created Feedback: " + createdFeedback);
        return ResponseEntity.status(HttpStatus.CREATED).body(convertToDto(feedback));
    }

    public ResponseEntity<List<FeedbackDto>> readAllFeedbacks() {
        List<Feedback> feedbacks = feedbackDao.findByDeletedAtIsNull();
        List<FeedbackDto> dtos = feedbacks.stream().map(this::convertToDto).collect(Collectors.toList());
        System.out.println("List of Feedbacks: " + dtos);
        return ResponseEntity.status(HttpStatus.OK).body(dtos);
    }

    public ResponseEntity<FeedbackDto> readFeedback(Long id) {
        try {
            Feedback feedback = feedbackDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(RuntimeException::new);
            System.out.println("Feedback: " + feedback);
            FeedbackDto feedbackDto = convertToDto(feedback);
            return ResponseEntity.status(HttpStatus.OK).body(feedbackDto);
        } catch (RuntimeException e) {
            System.out.println("Feedback not found for Id: " + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    public ResponseEntity<FeedbackDto> updateFeedback(Long id, FeedbackDto dto) {
        try {
            Feedback feedback = feedbackDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(RuntimeException::new);
            BeanUtils.copyProperties(dto, feedback, "id", "createdBy", "createdAt", "lead");
            Feedback updatedFeedback = feedbackDao.save(feedback);
            System.out.println("Updated Feedback: " + updatedFeedback);
            FeedbackDto feedbackDto = convertToDto(updatedFeedback);
            return ResponseEntity.status(HttpStatus.OK).body(feedbackDto);
        } catch (RuntimeException e) {
            System.out.println("Feedback not found for Id: " + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    @Transactional
    public ResponseEntity<FeedbackDto> softDeleteFeedback(Long id) {
        try {
            Feedback feedback = feedbackDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(RuntimeException::new);
            feedback.setDeletedAt(LocalDateTime.now());
            Feedback deletedFeedback = feedbackDao.save(feedback);
            FeedbackDto feedbackDto = convertToDto(deletedFeedback);
            System.out.println("Deleted Feedback: " + deletedFeedback);
            return ResponseEntity.status(HttpStatus.OK).body(feedbackDto);
        } catch (RuntimeException e) {
            System.out.println("Feedback not found for Id: " + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    private FeedbackDto convertToDto(Feedback feedback) {
        FeedbackDto dto = new FeedbackDto();
        dto.setId(feedback.getId());
        dto.setLeadId(feedback.getLead().getId());
        dto.setLeadName(feedback.getLead().getName());
        dto.setRating(feedback.getRating());
        dto.setComment(feedback.getComment());
        dto.setValidFrom(feedback.getValidFrom());
        dto.setValidTill(feedback.getValidTill());
        dto.setCreatedAt(feedback.getCreatedAt());
        dto.setUpdatedAt(feedback.getUpdatedAt());
        dto.setCreatedBy(feedback.getCreatedBy());
        dto.setModifiedBy(feedback.getModifiedBy());
        dto.setDeletedAt(feedback.getDeletedAt());
        dto.setVersion(feedback.getVersion());
        return dto;
    }

    public List<Feedback> readAllFeedbacksByLeadId(Long id) {
        return feedbackDao.findByLeadIdAndDeletedAtIsNull(id);
    }
}
