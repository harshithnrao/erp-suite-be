package com.ahgg.erp.fin.controller;

import com.ahgg.erp.fin.dto.ARTransactionDto;
import com.ahgg.erp.fin.service.ARTransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/ar-transactions")
@CrossOrigin("*")
public class ARTransactionController {

    @Autowired
    private ARTransactionService arTransactionService;

    @PostMapping
    public ResponseEntity<ARTransactionDto> createARTransaction(@RequestBody ARTransactionDto dto) {
        return arTransactionService.createARTransaction(dto);
    }

    @GetMapping
    public ResponseEntity<List<ARTransactionDto>> getAllARTransactions() {
        return arTransactionService.getAllARTransactions();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ARTransactionDto> getARTransactionById(@PathVariable Long id) {
        return arTransactionService.getARTransactionById(id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ARTransactionDto> updateARTransaction(@PathVariable Long id, @RequestBody ARTransactionDto dto) {
        return arTransactionService.updateARTransaction(id, dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ARTransactionDto> softDeleteARTransaction(@PathVariable Long id) {
        return arTransactionService.softDeleteARTransaction(id);
    }

    @GetMapping("/count")
    public ResponseEntity<Long> count(){
        return arTransactionService.count();
    }}
