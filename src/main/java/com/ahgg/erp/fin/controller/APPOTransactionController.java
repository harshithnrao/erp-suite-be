package com.ahgg.erp.fin.controller;

import com.ahgg.erp.fin.dto.APPOTransactionDto;
import com.ahgg.erp.fin.service.APPOTransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/ap-po-transactions")
@CrossOrigin("*")
public class APPOTransactionController {

    @Autowired
    private APPOTransactionService apPOTransactionService;

    @PostMapping
    public ResponseEntity<APPOTransactionDto> createAPPOTransaction(@RequestBody APPOTransactionDto apPOTransactionDto) {
        return apPOTransactionService.createAPPOTransaction(apPOTransactionDto);
    }

    @GetMapping
    public ResponseEntity<List<APPOTransactionDto>> getAllAPPOTransactions() {
        return apPOTransactionService.getAllAPPOTransactions();
    }

    @GetMapping("/{id}")
    public ResponseEntity<APPOTransactionDto> getAPPOTransactionById(@PathVariable Long id) {
        return apPOTransactionService.getAPPOTransactionById(id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<APPOTransactionDto> updateAPPOTransaction(@PathVariable Long id, @RequestBody APPOTransactionDto apPOTransactionDto) {
        return apPOTransactionService.updateAPPOTransaction(id, apPOTransactionDto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<APPOTransactionDto> softDeleteAPPOTransaction(@PathVariable Long id) {
        return apPOTransactionService.softDeleteAPPOTransaction(id);
    }

    @GetMapping("/count")
    public ResponseEntity<Long> count(){
        return apPOTransactionService.count();
    }
}
