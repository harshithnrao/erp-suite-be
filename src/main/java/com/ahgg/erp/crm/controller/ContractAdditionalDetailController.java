package com.ahgg.erp.crm.controller;

import com.ahgg.erp.crm.dto.ContractAdditionalDetailDto;
import com.ahgg.erp.crm.service.ContractAdditionalDetailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/contract-additional-details")
@CrossOrigin("*")
public class ContractAdditionalDetailController {

    @Autowired
    private ContractAdditionalDetailService contractAdditionalDetailsService;

    @PostMapping
    public ResponseEntity<ContractAdditionalDetailDto> createContractAdditionalDetails(@RequestBody ContractAdditionalDetailDto additionalDetailsDto) {
        return contractAdditionalDetailsService.createContractAdditionalDetails(additionalDetailsDto);
    }

    @GetMapping
    public ResponseEntity<List<ContractAdditionalDetailDto>> readAllContractAdditionalDetails() {
        return contractAdditionalDetailsService.readAllContractAdditionalDetails();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ContractAdditionalDetailDto> readContractAdditionalDetails(@PathVariable Long id) {
        return contractAdditionalDetailsService.readContractAdditionalDetails(id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ContractAdditionalDetailDto> updateContractAdditionalDetails(
            @PathVariable Long id, @RequestBody ContractAdditionalDetailDto additionalDetailsDto) {
        return contractAdditionalDetailsService.updateContractAdditionalDetails(id, additionalDetailsDto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ContractAdditionalDetailDto> softDeleteContractAdditionalDetails(@PathVariable Long id) {
        return contractAdditionalDetailsService.softDeleteContractAdditionalDetails(id);
    }
}
