package com.ahgg.erp.scm.controller;


import com.ahgg.erp.scm.dto.DistributionCenterCountDto;
import com.ahgg.erp.scm.model.DistributionCenter;
import com.ahgg.erp.scm.service.DistributionCenterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("api/v1/distribution-centers")
@CrossOrigin("*")
public class DistributionCenterController {

    @Autowired
    DistributionCenterService distributionCenterService;

    @PostMapping
    public ResponseEntity<DistributionCenter> createDistributionCenter(@RequestBody DistributionCenter distributionCenter) {
        return distributionCenterService.createDistributionCenter(distributionCenter);
    }

    @GetMapping
    public ResponseEntity<List<DistributionCenter>> readAllDistributionCenters() {
        return distributionCenterService.readAllDistributionCenters();
    }

    @GetMapping("/{id}")
    public ResponseEntity<DistributionCenter> readDistributionCenter(@PathVariable Long id) {
        return distributionCenterService.readDistributionCenter(id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<DistributionCenter> updateDistributionCenter(@PathVariable Long id, @RequestBody DistributionCenter distributionCenter) {
        return distributionCenterService.updateDistributionCenter(id, distributionCenter);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<DistributionCenter> deleteDistributionCenter(@PathVariable Long id) {
        return distributionCenterService.deleteDistributionCenter(id);
    }
    @GetMapping("/count")
    public ResponseEntity<DistributionCenterCountDto> getAllDistributionCentersCount() {
        Long distributionCenterCount = distributionCenterService.getCountOfAllDistributionCenters();
        DistributionCenterCountDto response = new DistributionCenterCountDto("Total distribution centers", distributionCenterCount);
        return ResponseEntity.ok(response);
    }


}

