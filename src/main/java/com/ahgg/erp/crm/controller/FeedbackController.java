package com.ahgg.erp.crm.controller;

import com.ahgg.erp.crm.dto.FeedbackDto;
import com.ahgg.erp.crm.service.FeedbackService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/feedbacks")
@CrossOrigin("*")
public class FeedbackController {

    @Autowired
    private FeedbackService feedbackService;

    @PostMapping
    public ResponseEntity<FeedbackDto> createFeedback(@RequestBody FeedbackDto dto) {
        return feedbackService.createFeedback(dto);
    }

    @GetMapping
    public ResponseEntity<List<FeedbackDto>> getAllFeedbacks() {
        return feedbackService.readAllFeedbacks();
    }

    @GetMapping("/{id}")
    public ResponseEntity<FeedbackDto> getFeedbackById(@PathVariable Long id) {
        return feedbackService.readFeedback(id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<FeedbackDto> updateFeedback(
            @PathVariable Long id, @RequestBody FeedbackDto dto) {
        return feedbackService.updateFeedback(id, dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<FeedbackDto> softDeleteFeedback(@PathVariable Long id) {
        return feedbackService.softDeleteFeedback(id);
    }
}
