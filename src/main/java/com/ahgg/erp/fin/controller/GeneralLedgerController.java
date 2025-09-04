package com.ahgg.erp.fin.controller;

import com.ahgg.erp.fin.dto.GeneralLedgerDto;
import com.ahgg.erp.fin.service.GeneralLedgerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/general-ledgers")
@CrossOrigin("*")
public class GeneralLedgerController {

    @Autowired
    private GeneralLedgerService generalLedgerService;

    @PostMapping
    public ResponseEntity<GeneralLedgerDto> createGeneralLedger(@RequestBody GeneralLedgerDto dto) {
        return generalLedgerService.createGeneralLedger(dto);
    }

    @GetMapping
    public ResponseEntity<List<GeneralLedgerDto>> getAllGeneralLedgers() {
        return generalLedgerService.getAllGeneralLedgers();
    }

    @GetMapping("/{id}")
    public ResponseEntity<GeneralLedgerDto> getGeneralLedgerById(@PathVariable Long id) {
        return generalLedgerService.getGeneralLedgerById(id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<GeneralLedgerDto> updateGeneralLedger(@PathVariable Long id, @RequestBody GeneralLedgerDto dto) {
        return generalLedgerService.updateGeneralLedger(id, dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<GeneralLedgerDto> softDeleteGeneralLedger(@PathVariable Long id) {
        return generalLedgerService.softDeleteGeneralLedger(id);
    }

    @GetMapping("/count")
    public ResponseEntity<Long> count(){
        return generalLedgerService.count();
    }
}
