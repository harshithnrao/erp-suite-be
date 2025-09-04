package com.ahgg.erp.scm.controller;

import com.ahgg.erp.scm.dto.VendorCountDto;
import com.ahgg.erp.scm.model.Vendor;
import com.ahgg.erp.scm.service.VendorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/vendors")
@CrossOrigin("*")
public class VendorController {

    @Autowired
    VendorService vendorService;

    @PostMapping
    public ResponseEntity<Vendor> createVendor(@RequestBody Vendor vendor){
        return vendorService.createVendor(vendor);
    }

    @GetMapping
    public ResponseEntity<List<Vendor>> readAllVendors(){
        return vendorService.readAllVendors();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Vendor> readVendor(@PathVariable Long id){
        return vendorService.readVendor(id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Vendor> updateVendor(@PathVariable Long id, @RequestBody Vendor vendor){
        return vendorService.updateVendor(id, vendor);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Vendor> softDeleteVendor(@PathVariable Long id){
        return vendorService.softDeleteVendor(id);
    }

    @GetMapping("/count")
    public ResponseEntity<VendorCountDto> getAllVendorsCount() {
        Long vendorCount = vendorService.getCountOfAllVendors();
        VendorCountDto response = new VendorCountDto("Total vendors", vendorCount);
        return ResponseEntity.ok(response);
    }

}
