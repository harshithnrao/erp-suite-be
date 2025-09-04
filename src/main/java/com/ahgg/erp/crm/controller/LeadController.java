package com.ahgg.erp.crm.controller;

import com.ahgg.erp.crm.dto.LeadCountDto;
import com.ahgg.erp.crm.dto.LeadDto;
import com.ahgg.erp.crm.service.LeadService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/leads")
@CrossOrigin("*")
public class LeadController {

    @Autowired
    private LeadService leadService;

    @PostMapping
    public ResponseEntity<LeadDto> createLead(@RequestBody LeadDto dto) {
        return leadService.createLead(dto);
    }

    @GetMapping
    public ResponseEntity<List<LeadDto>> getAllLeads() {
        return leadService.readAllLeads();
    }

    @GetMapping("/{id}")
    public ResponseEntity<LeadDto> getLeadById(@PathVariable Long id) {
        return leadService.readLead(id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<LeadDto> updateLead(@PathVariable Long id, @RequestBody LeadDto dto) {
        return leadService.updateLead(id, dto);
    }
    @GetMapping("/count")
    public ResponseEntity<LeadCountDto> getAllLeadsCount() {
        Long leadCount = leadService.getCountOfAllLeads();
        LeadCountDto response = new LeadCountDto("Total leads", leadCount);
        return ResponseEntity.ok(response);
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<LeadDto> softDeleteLead(@PathVariable Long id) {
        return leadService.softDeleteLead(id);
    }

}
