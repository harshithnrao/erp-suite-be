package com.ahgg.erp.fin.controller;

import com.ahgg.erp.fin.dto.AuditScheduleDto;
import com.ahgg.erp.fin.dto.MonthlyAuditDto;
import com.ahgg.erp.fin.model.AuditSchedule;
import com.ahgg.erp.fin.service.AuditScheduleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.YearMonth;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/audit-schedules")
@CrossOrigin("*")
public class AuditScheduleController {

    @Autowired
    private AuditScheduleService auditScheduleService;

    @PostMapping
    public ResponseEntity<AuditScheduleDto> createAuditSchedule(@RequestBody AuditScheduleDto dto) {
        return auditScheduleService.createAuditSchedule(dto);
    }

    @GetMapping
    public ResponseEntity<List<AuditScheduleDto>> getAllAuditSchedules() {
        return auditScheduleService.getAllAuditSchedules();
    }

    @GetMapping("/{id}")
    public ResponseEntity<AuditScheduleDto> getAuditScheduleById(@PathVariable Long id) {
        return auditScheduleService.getAuditScheduleById(id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<AuditScheduleDto> updateAuditSchedule(@PathVariable Long id, @RequestBody AuditScheduleDto dto) {
        return auditScheduleService.updateAuditSchedule(id, dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<AuditScheduleDto> softDeleteAuditSchedule(@PathVariable Long id) {
        return auditScheduleService.softDeleteAuditSchedule(id);
    }

    @GetMapping("/count")
    public ResponseEntity<Long> count(){
        return auditScheduleService.count();
    }

    @GetMapping("/previous/monthly")
    public ResponseEntity<List<MonthlyAuditDto>> getPreviousAuditsByMonth() {
        Map<YearMonth, List<AuditSchedule>> auditsByMonth = auditScheduleService.getPreviousAuditsByMonth();
        List<MonthlyAuditDto> response = auditsByMonth.entrySet().stream()
                .map(entry -> new MonthlyAuditDto(entry.getKey(), entry.getValue()))
                .collect(Collectors.toList());
        return ResponseEntity.ok(response);
    }

}
