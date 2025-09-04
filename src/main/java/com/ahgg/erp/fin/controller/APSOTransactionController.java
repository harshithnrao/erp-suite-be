package com.ahgg.erp.fin.controller;

import com.ahgg.erp.fin.dto.APSOTransactionDto;
import com.ahgg.erp.fin.service.APSOTransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/ap-so-transactions")
@CrossOrigin("*")
public class APSOTransactionController {

    @Autowired
    private APSOTransactionService apsoTransactionService;

    @PostMapping
    public ResponseEntity<APSOTransactionDto> createAPSOTransaction(@RequestBody APSOTransactionDto dto) {
        return apsoTransactionService.createAPSOTransaction(dto);
    }

    @GetMapping
    public ResponseEntity<List<APSOTransactionDto>> getAllAPSOTransactions() {
        return apsoTransactionService.getAllAPSOTransactions();
    }

    @GetMapping("/{id}")
    public ResponseEntity<APSOTransactionDto> getAPSOTransactionById(@PathVariable Long id) {
        return apsoTransactionService.getAPSOTransactionById(id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<APSOTransactionDto> updateAPSOTransaction(@PathVariable Long id, @RequestBody APSOTransactionDto dto) {
        return apsoTransactionService.updateAPSOTransaction(id, dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<APSOTransactionDto> softDeleteAPSOTransaction(@PathVariable Long id) {
        return apsoTransactionService.softDeleteAPSOTransaction(id);
    }

    @GetMapping("/count")
    public ResponseEntity<Long> count(){
        return apsoTransactionService.count();
    }
}
