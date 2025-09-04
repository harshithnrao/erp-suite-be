package com.ahgg.erp.scm.controller;

import com.ahgg.erp.scm.dto.ServiceOrderDetailDto;
import com.ahgg.erp.scm.service.ServiceOrderDetailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/service-order-details")
@CrossOrigin("*")
public class ServiceOrderDetailController {

    @Autowired
    private ServiceOrderDetailService serviceOrderDetailService;

    @PostMapping
    public ResponseEntity<ServiceOrderDetailDto> createServiceOrderDetail(@RequestBody ServiceOrderDetailDto dto) {
        return serviceOrderDetailService.createServiceOrderDetail(dto);
    }

    @GetMapping
    public ResponseEntity<List<ServiceOrderDetailDto>> readAllServiceOrderDetails() {
        return serviceOrderDetailService.readAllServiceOrderDetails();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ServiceOrderDetailDto> readServiceOrderDetail(@PathVariable Long id) {
        return serviceOrderDetailService.readServiceOrderDetail(id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ServiceOrderDetailDto> updateServiceOrderDetail(
            @PathVariable Long id, @RequestBody ServiceOrderDetailDto dto) {
        return serviceOrderDetailService.updateServiceOrderDetail(id, dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ServiceOrderDetailDto> softDeleteServiceOrderDetail(@PathVariable Long id) {
        return serviceOrderDetailService.softDeleteServiceOrderDetail(id);
    }
}
