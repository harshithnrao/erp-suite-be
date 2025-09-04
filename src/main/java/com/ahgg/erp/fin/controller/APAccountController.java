package com.ahgg.erp.fin.controller;

import com.ahgg.erp.fin.dto.APAccountDto;
import com.ahgg.erp.fin.service.APAccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/ap-accounts")
@CrossOrigin("*")
public class APAccountController {

    @Autowired
    private APAccountService APAccountService;

    @PostMapping
    public ResponseEntity<APAccountDto> createAccountPayable(@RequestBody APAccountDto APAccountDto) {
        return APAccountService.createAccountPayable(APAccountDto);
    }

    @GetMapping
    public ResponseEntity<List<APAccountDto>> readAllAccountsPayable() {
        return APAccountService.readAllAccountsPayable();
    }

    @GetMapping("/{id}")
    public ResponseEntity<APAccountDto> readAccountPayable(@PathVariable Long id) {
        return APAccountService.readAccountPayable(id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<APAccountDto> updateAccountPayable(@PathVariable Long id, @RequestBody APAccountDto APAccountDto) {
        return APAccountService.updateAccountPayable(id, APAccountDto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<APAccountDto> softDeleteAccountPayable(@PathVariable Long id) {
        return APAccountService.softDeleteAccountPayable(id);
    }

    @GetMapping("/count")
    public ResponseEntity<Long> countActiveAccountsPayable() {
        return APAccountService.countByDeletedAtIsNull();
    }
}
