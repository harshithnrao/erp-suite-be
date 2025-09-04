package com.ahgg.erp.crm.controller;

import com.ahgg.erp.crm.dto.ProposalCountDto;
import com.ahgg.erp.crm.dto.ProposalDto;
import com.ahgg.erp.crm.service.ProposalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/proposals")
@CrossOrigin("*")
public class ProposalController {

    @Autowired
    private ProposalService proposalService;

    @PostMapping
    public ResponseEntity<ProposalDto> createProposal(@RequestBody ProposalDto dto) {
        return proposalService.createProposal(dto);
    }

    @GetMapping
    public ResponseEntity<List<ProposalDto>> getAllProposals() {
        return proposalService.readAllProposals();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProposalDto> getProposalById(@PathVariable Long id) {
        return proposalService.readProposal(id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProposalDto> updateProposal(@PathVariable Long id, @RequestBody ProposalDto dto) {
        return proposalService.updateProposal(id, dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ProposalDto> softDeleteProposal(@PathVariable Long id) {
        return proposalService.softDeleteProposal(id);
    }
    @GetMapping("/count")
    public ResponseEntity<ProposalCountDto> getAllProposalsCount() {
        Long proposalCount = proposalService.getCountOfAllProposals();
        ProposalCountDto response = new ProposalCountDto("Total proposals", proposalCount);
        return ResponseEntity.ok(response);
    }

}
