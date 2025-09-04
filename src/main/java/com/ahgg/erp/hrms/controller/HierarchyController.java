package com.ahgg.erp.hrms.controller;

import com.ahgg.erp.hrms.dto.HierarchyDto;
import com.ahgg.erp.hrms.service.HierarchyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/hierarchies")
@CrossOrigin("*")
public class HierarchyController {

    @Autowired
    private HierarchyService hierarchyService;

    @PostMapping
    public ResponseEntity<HierarchyDto> createHierarchy(@RequestBody HierarchyDto hierarchyDto) {
        return hierarchyService.createHierarchy(hierarchyDto);
    }

    @GetMapping
    public ResponseEntity<List<HierarchyDto>> readAllHierarchies() {
        return hierarchyService.readAllHierarchies();
    }

    @GetMapping("/{id}")
    public ResponseEntity<HierarchyDto> readHierarchy(@PathVariable Long id) {
        return hierarchyService.readHierarchy(id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<HierarchyDto> updateHierarchy(
            @PathVariable Long id, @RequestBody HierarchyDto hierarchyDto) {
        return hierarchyService.updateHierarchy(id, hierarchyDto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<HierarchyDto> softDeleteHierarchy(@PathVariable Long id) {
        return hierarchyService.softDeleteHierarchy(id);
    }
}
