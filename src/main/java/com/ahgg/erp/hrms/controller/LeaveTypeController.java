package com.ahgg.erp.hrms.controller;

import com.ahgg.erp.hrms.dto.LeaveTypeDto;
import com.ahgg.erp.hrms.service.LeaveTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/leave-types")
@CrossOrigin("*")
public class LeaveTypeController {

    @Autowired
    private LeaveTypeService leaveTypeService;

    @PostMapping
    public ResponseEntity<LeaveTypeDto> createLeaveType(@RequestBody LeaveTypeDto leaveTypeDto) {
        return leaveTypeService.createLeaveType(leaveTypeDto);
    }

    @GetMapping
    public ResponseEntity<List<LeaveTypeDto>> readAllLeaveTypes() {
        return leaveTypeService.readAllLeaveTypes();
    }

    @GetMapping("/{id}")
    public ResponseEntity<LeaveTypeDto> readLeaveType(@PathVariable Long id) {
        return leaveTypeService.readLeaveType(id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<LeaveTypeDto> updateLeaveType(
            @PathVariable Long id, @RequestBody LeaveTypeDto leaveTypeDto) {
        return leaveTypeService.updateLeaveType(id, leaveTypeDto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<LeaveTypeDto> softDeleteLeaveType(@PathVariable Long id) {
        return leaveTypeService.softDeleteLeaveType(id);
    }
}
