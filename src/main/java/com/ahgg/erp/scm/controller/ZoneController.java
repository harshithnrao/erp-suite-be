package com.ahgg.erp.scm.controller;

import com.ahgg.erp.scm.dto.ZoneCountDto;
import com.ahgg.erp.scm.model.Zone;
import com.ahgg.erp.scm.service.ZoneService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("api/v1/zones")
@CrossOrigin("*")
public class ZoneController {

    @Autowired
    ZoneService zoneService;

    @PostMapping
    public ResponseEntity<Zone> createZone(@RequestBody Zone zone) {
        return zoneService.createZone(zone);
    }

    @GetMapping
    public ResponseEntity<List<Zone>> readAllZones() {
        return zoneService.readAllZones();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Zone> readZone(@PathVariable Long id) {
        return zoneService.readZone(id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Zone> updateZone(@PathVariable Long id, @RequestBody Zone zone) {
        return zoneService.updateZone(id, zone);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Zone> deleteZone(@PathVariable Long id) {
        return zoneService.softDeleteZone(id);
    }

    @GetMapping("/count")
    public ResponseEntity<ZoneCountDto> getAllZonesCount() {
        Long zoneCount = zoneService.getCountOfAllZones();
        ZoneCountDto response = new ZoneCountDto("Total zones", zoneCount);
        return ResponseEntity.ok(response);
    }

}