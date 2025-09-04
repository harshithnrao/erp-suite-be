package com.ahgg.erp.hrms.controller;

import com.ahgg.erp.hrms.dto.LeaveRequestDto;
import com.ahgg.erp.hrms.service.LeaveRequestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/leave-requests")
@CrossOrigin("*")
public class LeaveRequestController {

    @Autowired
    private LeaveRequestService leaveRequestService;

    @PostMapping
    public ResponseEntity<LeaveRequestDto> createLeaveRequest(@RequestBody LeaveRequestDto leaveRequestDto) {
        return leaveRequestService.createLeaveRequest(leaveRequestDto);
    }

    @GetMapping
    public ResponseEntity<List<LeaveRequestDto>> readAllLeaveRequests() {
        return leaveRequestService.readAllLeaveRequests();
    }

    @GetMapping("/{id}")
    public ResponseEntity<LeaveRequestDto> readLeaveRequest(@PathVariable Long id) {
        return leaveRequestService.readLeaveRequest(id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<LeaveRequestDto> updateLeaveRequest(
            @PathVariable Long id, @RequestBody LeaveRequestDto leaveRequestDto) {
        return leaveRequestService.updateLeaveRequest(id, leaveRequestDto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<LeaveRequestDto> softDeleteLeaveRequest(@PathVariable Long id) {
        return leaveRequestService.softDeleteLeaveRequest(id);
    }
}
