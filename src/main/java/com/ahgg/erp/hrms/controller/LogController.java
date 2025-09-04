package com.ahgg.erp.hrms.controller;

import com.ahgg.erp.hrms.dto.LogDto;
import com.ahgg.erp.hrms.service.LogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/logs")
@CrossOrigin("*")
public class LogController {

    @Autowired
    private LogService logService;

    @PostMapping
    public ResponseEntity<LogDto> createLog(@RequestBody LogDto logDto) {
        return logService.createLog(logDto);
    }

    @GetMapping
    public ResponseEntity<List<LogDto>> readAllLogs() {
        return logService.readAllLogs();
    }

    @GetMapping("/{id}")
    public ResponseEntity<LogDto> readLog(@PathVariable Long id) {
        return logService.readLog(id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<LogDto> updateLog(
            @PathVariable Long id, @RequestBody LogDto logDto) {
        return logService.updateLog(id, logDto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<LogDto> softDeleteLog(@PathVariable Long id) {
        return logService.softDeleteLog(id);
    }
}
