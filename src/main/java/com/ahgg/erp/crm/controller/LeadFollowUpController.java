package com.ahgg.erp.crm.controller;

import com.ahgg.erp.crm.dto.LeadFollowUpCountDto;
import com.ahgg.erp.crm.dto.LeadFollowUpDto;
import com.ahgg.erp.crm.service.LeadFollowUpService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/lead-follow-ups")
@CrossOrigin("*")
public class LeadFollowUpController {

    @Autowired
    private LeadFollowUpService leadFollowUpService;

    @PostMapping
    public ResponseEntity<LeadFollowUpDto> createLeadFollowUp(@RequestBody LeadFollowUpDto dto) {
        return leadFollowUpService.createLeadFollowUp(dto);
    }

    @GetMapping
    public ResponseEntity<List<LeadFollowUpDto>> getAllLeadFollowUps() {
        return leadFollowUpService.readAllLeadFollowUps();
    }

    @GetMapping("/{id}")
    public ResponseEntity<LeadFollowUpDto> getLeadFollowUpById(@PathVariable Long id) {
        return leadFollowUpService.readLeadFollowUp(id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<LeadFollowUpDto> updateLeadFollowUp(@PathVariable Long id, @RequestBody LeadFollowUpDto dto) {
        return leadFollowUpService.updateLeadFollowUp(id, dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<LeadFollowUpDto> softDeleteLeadFollowUp(@PathVariable Long id) {
        return leadFollowUpService.softDeleteLeadFollowUp(id);
    }
    @GetMapping("/count/today")
    public ResponseEntity<LeadFollowUpCountDto> getTodayLeadFollowUpCount() {
        Long followUpCount = leadFollowUpService.getTodayLeadFollowUpCount();
        LeadFollowUpCountDto response = new LeadFollowUpCountDto("Total lead follow-ups today", followUpCount);
        return ResponseEntity.ok(response);
    }

}
