package com.ahgg.erp.crm.controller;

import com.ahgg.erp.crm.dto.CustomerCountDto;
import com.ahgg.erp.crm.dto.CustomerLoginDto;
import com.ahgg.erp.crm.model.Customer;
import com.ahgg.erp.crm.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/customers")
@CrossOrigin("*")
public class CustomerController {

    @Autowired
    CustomerService customerService;

    @PostMapping
    public ResponseEntity<Customer> createCustomer(@RequestBody Customer customer) {
        return customerService.createCustomer(customer);
    }

    @GetMapping
    public ResponseEntity<List<Customer>> readAllCustomers() {
        return customerService.readAllCustomers();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Customer> readCustomer(@PathVariable Long id) {
        return customerService.readCustomer(id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Customer> updateCustomer(@PathVariable Long id, @RequestBody Customer customer) {
        return customerService.updateCustomer(id, customer);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Customer> softDeleteCustomer(@PathVariable Long id) {
        return customerService.softDeleteCustomer(id);
    }
    @GetMapping("/count")
    public ResponseEntity<CustomerCountDto> getAllCustomersCount() {
        Long customerCount = customerService.getCountOfAllCustomers();
        CustomerCountDto response = new CustomerCountDto("Total customers", customerCount);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/login")
    public ResponseEntity<Customer> loginCustomer(@RequestBody CustomerLoginDto customerLoginDto){
        return customerService.verifyCustomer(customerLoginDto.getEmail(),customerLoginDto.getPassword());
    }

}
