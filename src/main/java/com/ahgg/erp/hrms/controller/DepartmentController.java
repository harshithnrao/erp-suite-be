package com.ahgg.erp.hrms.controller;

import com.ahgg.erp.hrms.dto.DepartmentCountDto;
import com.ahgg.erp.hrms.model.Department;
import com.ahgg.erp.hrms.service.DepartmentService;
import lombok.Getter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/departments")
@CrossOrigin("*")
public class DepartmentController {

    @Autowired
    private DepartmentService departmentService;

    @PostMapping
    public ResponseEntity<Department> createDepartment(@RequestBody Department department) {
        return departmentService.createDepartment(department);
    }

    @GetMapping
    public ResponseEntity<List<Department>> readAllDepartments() {
        return departmentService.readAllDepartments();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Department> readDepartment(@PathVariable Long id) {
        return departmentService.readDepartment(id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Department> updateDepartment(
            @PathVariable Long id, @RequestBody Department department) {
        return departmentService.updateDepartment(id, department);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Department> softDeleteDepartment(@PathVariable Long id) {
        return departmentService.softDeleteDepartment(id);
    }

    @GetMapping("/count")
    public ResponseEntity<DepartmentCountDto> getAllDepartmentsCount() {
        Long departmentCount = departmentService.getCountOfAllDepartments();
        DepartmentCountDto response = new DepartmentCountDto("Total departments", departmentCount);
        return ResponseEntity.ok(response);
    }

}
