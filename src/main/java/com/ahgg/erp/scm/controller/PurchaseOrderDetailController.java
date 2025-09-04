package com.ahgg.erp.scm.controller;

import com.ahgg.erp.scm.dto.PurchaseOrderDetailDto;
import com.ahgg.erp.scm.service.PurchaseOrderDetailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/purchase-order-details")
public class PurchaseOrderDetailController {

    @Autowired
    private PurchaseOrderDetailService purchaseOrderDetailService;

    @PostMapping
    public ResponseEntity<PurchaseOrderDetailDto> createPurchaseOrderDetail(@RequestBody PurchaseOrderDetailDto purchaseOrderDetailDto) {
        return purchaseOrderDetailService.createPurchaseOrderDetail(purchaseOrderDetailDto);
    }

    @GetMapping
    public ResponseEntity<List<PurchaseOrderDetailDto>> getAllPurchaseOrderDetails() {
        return purchaseOrderDetailService.readAllPurchaseOrderDetails();
    }

    @GetMapping("/{id}")
    public ResponseEntity<PurchaseOrderDetailDto> getPurchaseOrderDetailById(@PathVariable Long id) {
        return purchaseOrderDetailService.readPurchaseOrderDetail(id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<PurchaseOrderDetailDto> updatePurchaseOrderDetail(
            @PathVariable Long id,
            @RequestBody PurchaseOrderDetailDto purchaseOrderDetailDto) {
        return purchaseOrderDetailService.updatePurchaseOrderDetail(id, purchaseOrderDetailDto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<PurchaseOrderDetailDto> softDeletePurchaseOrderDetail(@PathVariable Long id) {
        return purchaseOrderDetailService.softDeletePurchaseOrderDetail(id);
    }
}
