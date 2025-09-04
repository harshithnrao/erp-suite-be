package com.ahgg.erp.hrms.controller;

import com.ahgg.erp.hrms.dto.PayrollDto;
import com.ahgg.erp.hrms.service.PayrollService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/payrolls")
@CrossOrigin("*")
public class PayrollController {

    @Autowired
    private PayrollService payrollService;

    @PostMapping
    public ResponseEntity<PayrollDto> createPayroll(@RequestBody PayrollDto payrollDto) {
        return payrollService.createPayroll(payrollDto);
    }

    @GetMapping
    public ResponseEntity<List<PayrollDto>> readAllPayrolls() {
        return payrollService.readAllPayrolls();
    }

    @GetMapping("/{id}")
    public ResponseEntity<PayrollDto> readPayroll(@PathVariable Long id) {
        return payrollService.readPayroll(id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<PayrollDto> updatePayroll(
            @PathVariable Long id, @RequestBody PayrollDto payrollDto) {
        return payrollService.updatePayroll(id, payrollDto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<PayrollDto> softDeletePayroll(@PathVariable Long id) {
        return payrollService.softDeletePayroll(id);
    }
}
