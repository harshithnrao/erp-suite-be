package com.ahgg.erp.scm.controller;

import com.ahgg.erp.scm.model.ServiceOrderType;
import com.ahgg.erp.scm.service.ServiceOrderTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/service-order-types")
@CrossOrigin("*")
public class ServiceOrderTypeController {

    @Autowired
    ServiceOrderTypeService serviceOrderTypeService;

    @PostMapping
    public ResponseEntity<ServiceOrderType> createServiceOrderType(@RequestBody ServiceOrderType serviceOrderType) {
        return serviceOrderTypeService.createServiceOrderType(serviceOrderType);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ServiceOrderType> getServiceOrderType(@PathVariable Long id) {
        return serviceOrderTypeService.getServiceOrderType(id);
    }

    @GetMapping
    public ResponseEntity<List<ServiceOrderType>> getAllServiceOrderTypes() {
        return serviceOrderTypeService.getAllServiceOrderTypes();
    }

    @PutMapping("/{id}")
    public ResponseEntity<ServiceOrderType> updateServiceOrderType(@PathVariable Long id, @RequestBody ServiceOrderType serviceOrderType) {
        return serviceOrderTypeService.updateServiceOrderType(id, serviceOrderType);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ServiceOrderType> softDeleteServiceOrderType(@PathVariable Long id) {
        return serviceOrderTypeService.softDeleteServiceOrderType(id);
    }
}

