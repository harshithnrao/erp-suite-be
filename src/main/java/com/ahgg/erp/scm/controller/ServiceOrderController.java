package com.ahgg.erp.scm.controller;


import com.ahgg.erp.scm.dto.ServiceOrderCountDto;
import com.ahgg.erp.scm.dto.ServiceOrderDto;
import com.ahgg.erp.scm.service.ServiceOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/service-orders")
@CrossOrigin("*")
public class ServiceOrderController {

    @Autowired
    private ServiceOrderService serviceOrderService;

    @PostMapping
    public ResponseEntity<ServiceOrderDto> createServiceOrder(@RequestBody ServiceOrderDto dto) {
        return serviceOrderService.createServiceOrder(dto);
    }

    @GetMapping
    public ResponseEntity<List<ServiceOrderDto>> getAllServiceOrders() {
        return serviceOrderService.readAllServiceOrders();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ServiceOrderDto> getServiceOrderById(@PathVariable Long id) {
        return serviceOrderService.readServiceOrder(id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ServiceOrderDto> updateServiceOrder(
            @PathVariable Long id, @RequestBody ServiceOrderDto dto) {
        return serviceOrderService.updateServiceOrder(id, dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ServiceOrderDto> softDeleteServiceOrder(@PathVariable Long id) {
        return serviceOrderService.softDeleteServiceOrder(id);
    }
    @GetMapping("/count")
    public ResponseEntity<ServiceOrderCountDto> getAllServiceOrdersCount() {
        Long serviceOrderCount = serviceOrderService.getCountOfAllServiceOrders();
        ServiceOrderCountDto response = new ServiceOrderCountDto("Total service orders", serviceOrderCount);
        return ResponseEntity.ok(response);
    }

}

