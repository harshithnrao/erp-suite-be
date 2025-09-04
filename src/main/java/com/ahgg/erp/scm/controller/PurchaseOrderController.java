package com.ahgg.erp.scm.controller;

import com.ahgg.erp.scm.dto.PurchaseOrderCountDto;
import com.ahgg.erp.scm.dto.PurchaseOrderDto;
import com.ahgg.erp.scm.model.PurchaseOrder;
import com.ahgg.erp.scm.service.PurchaseOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/purchase-orders")
@CrossOrigin("*")
public class PurchaseOrderController {

    @Autowired
    private PurchaseOrderService purchaseOrderService;

    @PostMapping
    public ResponseEntity<PurchaseOrderDto> createPurchaseOrder(@RequestBody PurchaseOrderDto purchaseOrderDto) {
        return purchaseOrderService.createPurchaseOrder(purchaseOrderDto);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PurchaseOrderDto> readPurchaseOrder(@PathVariable Long id) {
        return purchaseOrderService.readPurchaseOrder(id);
    }

    @GetMapping
    public ResponseEntity<List<PurchaseOrderDto>> readAllPurchaseOrders() {
        return purchaseOrderService.readAllPurchaseOrders();
    }

    @PutMapping("/{id}")
    public ResponseEntity<PurchaseOrderDto> updatePurchaseOrder(@PathVariable Long id, @RequestBody PurchaseOrderDto purchaseOrderDto) {
        return purchaseOrderService.updatePurchaseOrder(id, purchaseOrderDto);
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<PurchaseOrderDto> softDeletePurchaseOrder(@PathVariable Long id) {
        return purchaseOrderService.softDeletePurchaseOrder(id);
    }
    @GetMapping("/count")
    public ResponseEntity<PurchaseOrderCountDto> getAllPurchaseOrdersCount() {
        Long purchaseOrderCount = purchaseOrderService.getCountOfAllPurchaseOrders();
        PurchaseOrderCountDto response = new PurchaseOrderCountDto("Total purchase orders", purchaseOrderCount);
        return ResponseEntity.ok(response);
    }

}

