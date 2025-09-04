package com.ahgg.erp.crm.controller;

import com.ahgg.erp.crm.dto.ContractCountDto;
import com.ahgg.erp.crm.dto.ContractDto;
import com.ahgg.erp.crm.service.ContractService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/contracts")
@CrossOrigin("*")
public class ContractController {

    @Autowired
    private ContractService contractService;

    @PostMapping
    public ResponseEntity<ContractDto> createContract(@RequestBody ContractDto contractDto) {
        return contractService.createContract(contractDto);
    }

    @GetMapping
    public ResponseEntity<List<ContractDto>> readAllContracts() {
        return contractService.readAllContracts();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ContractDto> readContract(@PathVariable Long id) {
        return contractService.readContract(id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ContractDto> updateContract(@PathVariable Long id, @RequestBody ContractDto contractDto) {
        return contractService.updateContract(id, contractDto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ContractDto> softDeleteContract(@PathVariable Long id) {
        return contractService.softDeleteContract(id);
    }
    @GetMapping("/count")
    public ResponseEntity<ContractCountDto> getAllContractsCount() {
        Long contractCount = contractService.getCountOfAllContracts();
        ContractCountDto response = new ContractCountDto("Total contracts", contractCount);
        return ResponseEntity.ok(response);
    }

}
