package com.ahgg.erp.fin.controller;


import com.ahgg.erp.fin.dto.InvoiceDto;
import com.ahgg.erp.fin.dto.OrderDto;
import com.ahgg.erp.fin.dto.TotalTaxDto;
import com.ahgg.erp.fin.service.InvoiceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/invoices")
@CrossOrigin("*")
public class InvoiceController {

    @Autowired
    private InvoiceService invoiceService;

    @PostMapping
    public ResponseEntity<InvoiceDto> createInvoice(@RequestBody InvoiceDto dto) {
        return invoiceService.createInvoice(dto);
    }

    @GetMapping("/{id}")
    public ResponseEntity<InvoiceDto> readInvoice(@PathVariable Long id) {
        return invoiceService.readInvoice(id);
    }

    @GetMapping
    public ResponseEntity<List<InvoiceDto>> readAllInvoice() {
        return invoiceService.readAllOrders();
    }
    @PutMapping("/{id}")
    public ResponseEntity<InvoiceDto> updateInvoice(@PathVariable Long id, @RequestBody InvoiceDto dto) {
        return invoiceService.updateInvoice(id, dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<InvoiceDto> softDeleteInvoice(@PathVariable Long id) {
        return invoiceService.softDeleteInvoice(id);
    }

    @GetMapping("/count")
    public ResponseEntity<Long> count(){
        return invoiceService.count();
    }

    @GetMapping("/total-tax-amount")
    public ResponseEntity<TotalTaxDto> getTotalTaxAmount() {
        Double totalTax = invoiceService.getTotalTaxAmount();
        TotalTaxDto response = new TotalTaxDto("Total tax amount from invoices", totalTax);
        return ResponseEntity.ok(response);
    }

}
