package com.ahgg.erp.crm.controller;

import com.ahgg.erp.crm.dto.CustomerDetailDto;
import com.ahgg.erp.crm.service.CustomerDetailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/customer-details")
@CrossOrigin("*")
public class CustomerDetailController {

    @Autowired
    private CustomerDetailService customerDetailService;

    @PostMapping
    public ResponseEntity<CustomerDetailDto> createCustomerDetail(@RequestBody CustomerDetailDto customerDetailDto) {
        return customerDetailService.createCustomerDetail(customerDetailDto);
    }

    @GetMapping
    public ResponseEntity<List<CustomerDetailDto>> readAllCustomerDetails() {
        return customerDetailService.readAllCustomerDetails();
    }

    @GetMapping("/{id}")
    public ResponseEntity<CustomerDetailDto> readCustomerDetail(@PathVariable Long id) {
        return customerDetailService.readCustomerDetail(id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CustomerDetailDto> updateCustomerDetail(@PathVariable Long id, @RequestBody CustomerDetailDto customerDetailDto) {
        return customerDetailService.updateCustomerDetail(id, customerDetailDto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<CustomerDetailDto> softDeleteCustomerDetail(@PathVariable Long id) {
        return customerDetailService.softDeleteCustomerDetail(id);
    }
}
