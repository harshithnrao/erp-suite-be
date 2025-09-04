package com.ahgg.erp.fin.controller;

import com.ahgg.erp.fin.dto.ARAccountDto;
import com.ahgg.erp.fin.service.ARAccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
    @RequestMapping("/api/v1/ar-accounts")
@CrossOrigin("*")
public class ARAccountController {

    @Autowired
    private ARAccountService ARAccountService;

    @PostMapping
    public ResponseEntity<ARAccountDto> createAccountReceivable(@RequestBody ARAccountDto dto) {
        return ARAccountService.createAccountReceivable(dto);
    }

    @GetMapping
    public ResponseEntity<List<ARAccountDto>> readAllAccountsPayable() {
        return ARAccountService.readAllAccountsPayable();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ARAccountDto> readAccountReceivable(@PathVariable Long id) {
        return ARAccountService.readAccountReceivable(id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ARAccountDto> updateAccountReceivable(@PathVariable Long id, @RequestBody ARAccountDto dto) {
        return ARAccountService.updateAccountReceivable(id, dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ARAccountDto> softDeleteAccountReceivable(@PathVariable Long id) {
        return ARAccountService.softDeleteAccountReceivable(id);
    }
    @GetMapping("/count")
    public ResponseEntity<Long> countActiveAccountsPayable() {
        return ARAccountService.countByDeletedAtIsNull();
    }
}
