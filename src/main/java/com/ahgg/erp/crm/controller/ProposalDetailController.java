package com.ahgg.erp.crm.controller;

import com.ahgg.erp.crm.dto.ProposalDetailDto;
import com.ahgg.erp.crm.service.ProposalDetailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/proposal-details")
@CrossOrigin("*")
public class ProposalDetailController {

    @Autowired
    private ProposalDetailService proposalDetailService;

    @PostMapping
    public ResponseEntity<ProposalDetailDto> createProposalDetail(@RequestBody ProposalDetailDto proposalDetailDto) {
        return proposalDetailService.createProposalDetail(proposalDetailDto);
    }

    @GetMapping
    public ResponseEntity<List<ProposalDetailDto>> readAllProposalDetails() {
        return proposalDetailService.readAllProposalDetails();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProposalDetailDto> readProposalDetail(@PathVariable Long id) {
        return proposalDetailService.readProposalDetail(id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProposalDetailDto> updateProposalDetail(@PathVariable Long id, @RequestBody ProposalDetailDto proposalDetailDto) {
        return proposalDetailService.updateProposalDetail(id, proposalDetailDto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ProposalDetailDto> softDeleteProposalDetail(@PathVariable Long id) {
        return proposalDetailService.softDeleteProposalDetail(id);
    }
}
