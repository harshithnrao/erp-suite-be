package com.ahgg.erp.crm.controller;

import com.ahgg.erp.crm.dto.ContractDetailDto;
import com.ahgg.erp.crm.service.ContractDetailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/contract-details")
@CrossOrigin("*")
public class ContractDetailController {

    @Autowired
    private ContractDetailService contractDetailService;

    @PostMapping
    public ResponseEntity<ContractDetailDto> createContractDetail(@RequestBody ContractDetailDto contractDetailDto) {
        return contractDetailService.createContractDetail(contractDetailDto);
    }

    @GetMapping
    public ResponseEntity<List<ContractDetailDto>> readAllContractDetails() {
        return contractDetailService.readAllContractDetails();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ContractDetailDto> readContractDetail(@PathVariable Long id) {
        return contractDetailService.readContractDetail(id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ContractDetailDto> updateContractDetail(
            @PathVariable Long id, @RequestBody ContractDetailDto contractDetailDto) {
        return contractDetailService.updateContractDetail(id, contractDetailDto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ContractDetailDto> softDeleteContractDetail(@PathVariable Long id) {
        return contractDetailService.softDeleteContractDetail(id);
    }
}
