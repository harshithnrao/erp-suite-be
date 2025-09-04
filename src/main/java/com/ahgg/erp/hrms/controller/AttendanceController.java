package com.ahgg.erp.hrms.controller;

import com.ahgg.erp.hrms.dto.AttendanceCountDto;
import com.ahgg.erp.hrms.dto.AttendanceDto;
import com.ahgg.erp.hrms.service.AttendanceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/attendances")
@CrossOrigin("*")
public class AttendanceController {

    @Autowired
    private AttendanceService attendanceService;

    @PostMapping
    public ResponseEntity<AttendanceDto> createAttendance(@RequestBody AttendanceDto attendanceDto) {
        return attendanceService.createAttendance(attendanceDto);
    }

    @GetMapping
    public ResponseEntity<List<AttendanceDto>> readAllAttendances() {
        return attendanceService.readAllAttendances();
    }

    @GetMapping("/{id}")
    public ResponseEntity<AttendanceDto> readAttendance(@PathVariable Long id) {
        return attendanceService.readAttendance(id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<AttendanceDto> updateAttendance(
            @PathVariable Long id, @RequestBody AttendanceDto attendanceDto) {
        return attendanceService.updateAttendance(id, attendanceDto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<AttendanceDto> softDeleteAttendance(@PathVariable Long id) {
        return attendanceService.softDeleteAttendance(id);
    }

    @GetMapping("/count")
    public ResponseEntity<AttendanceCountDto> getTodayAttendanceCount() {
        Long attendanceCount = attendanceService.getTodayAttendanceCount();
        AttendanceCountDto response = new AttendanceCountDto("Today's attendance", attendanceCount);
        return ResponseEntity.ok(response);
    }

}
