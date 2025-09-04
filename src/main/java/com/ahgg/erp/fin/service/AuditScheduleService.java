package com.ahgg.erp.fin.service;

import com.ahgg.erp.fin.dao.AuditScheduleDao;
import com.ahgg.erp.fin.dto.AuditScheduleDto;
import com.ahgg.erp.fin.model.AuditSchedule;
import com.ahgg.erp.hrms.dao.EmployeeDao;
import com.ahgg.erp.hrms.model.Employee;
import jakarta.transaction.Transactional;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.Month;
import java.time.YearMonth;
import java.util.Map;
import java.util.stream.Collectors;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class AuditScheduleService {

    @Autowired
    private AuditScheduleDao auditScheduleDao;

    @Autowired
    private EmployeeDao employeeDao;

    public ResponseEntity<AuditScheduleDto> createAuditSchedule(AuditScheduleDto dto) {
        AuditSchedule auditSchedule = new AuditSchedule();
        try {
            Employee employee = employeeDao.findByIdAndDeletedAtIsNull(dto.getEmployeeId())
                    .orElseThrow(() -> new RuntimeException("Employee Not Found For Id : " + dto.getEmployeeId()));
            auditSchedule.setEmployee(employee);
        } catch (RuntimeException e) {
            System.out.println("Employee Not Found For Id : " + dto.getEmployeeId());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        BeanUtils.copyProperties(dto, auditSchedule, "id", "employee");
        AuditSchedule createdAuditSchedule = auditScheduleDao.save(auditSchedule);
        System.out.println("Created AuditSchedule : " + createdAuditSchedule);
        return ResponseEntity.status(HttpStatus.CREATED).body(convertToDto(createdAuditSchedule));
    }



    public ResponseEntity<List<AuditScheduleDto>> getAllAuditSchedules() {
        List<AuditScheduleDto> auditSchedules = auditScheduleDao.findByDeletedAtIsNull().stream()
                .map(this::convertToDto)
                .toList();
        System.out.println("AuditSchedules: " + auditSchedules);
        return ResponseEntity.status(HttpStatus.OK).body(auditSchedules);
    }

    public ResponseEntity<AuditScheduleDto> getAuditScheduleById(Long id) {
        try {
            AuditSchedule auditSchedule = auditScheduleDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(() -> new RuntimeException("AuditSchedule Not Found : " + id));
            System.out.println("AuditSchedule : " + auditSchedule);
            return ResponseEntity.status(HttpStatus.OK).body(convertToDto(auditSchedule));
        } catch (RuntimeException e) {
            System.out.println("AuditSchedule Not Found : " + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    public ResponseEntity<AuditScheduleDto> updateAuditSchedule(Long id, AuditScheduleDto dto) {
        try {
            AuditSchedule auditSchedule = auditScheduleDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(() -> new RuntimeException("AuditSchedule Not Found : " + id));
            BeanUtils.copyProperties(dto, auditSchedule, "id", "createdBy", "createdAt", "employee");
            AuditScheduleDto updatedAuditSchedule = convertToDto(auditScheduleDao.save(auditSchedule));
            System.out.println("Updated AuditSchedule : " + updatedAuditSchedule);
            return ResponseEntity.status(HttpStatus.OK).body(updatedAuditSchedule);
        } catch (RuntimeException e) {
            System.out.println("AuditSchedule Not Found : " + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    @Transactional
    public ResponseEntity<AuditScheduleDto> softDeleteAuditSchedule(Long id) {
        try {
            AuditSchedule auditSchedule = auditScheduleDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(() -> new RuntimeException("AuditSchedule Not Found : " + id));
            auditSchedule.setDeletedAt(LocalDateTime.now());
            AuditSchedule deletedAuditSchedule = auditScheduleDao.save(auditSchedule);
            System.out.println("Deleted AuditSchedule: " + deletedAuditSchedule);
            return ResponseEntity.status(HttpStatus.OK).body(convertToDto(deletedAuditSchedule));
        } catch (RuntimeException e) {
            System.out.println("AuditSchedule Not Found : " + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
    private AuditScheduleDto convertToDto(AuditSchedule auditSchedule) {
        AuditScheduleDto dto = new AuditScheduleDto();
        dto.setId(auditSchedule.getId());
        dto.setEmployeeId(auditSchedule.getEmployee().getId());
        dto.setEmployeeName(auditSchedule.getEmployee().getName());
        dto.setAuditDate(auditSchedule.getAuditDate());
        dto.setAuditType(auditSchedule.getAuditType());
        dto.setFromAccount(auditSchedule.getFromAccount());
        dto.setToAccount(auditSchedule.getToAccount());
        dto.setOutcome(auditSchedule.getOutcome());
        dto.setRemarks(auditSchedule.getRemarks());
        dto.setValidFrom(auditSchedule.getValidFrom());
        dto.setValidTill(auditSchedule.getValidTill());
        dto.setCreatedAt(auditSchedule.getCreatedAt());
        dto.setUpdatedAt(auditSchedule.getUpdatedAt());
        dto.setCreatedBy(auditSchedule.getCreatedBy());
        dto.setModifiedBy(auditSchedule.getModifiedBy());
        dto.setDeletedAt(auditSchedule.getDeletedAt());
        dto.setVersion(auditSchedule.getVersion());
        return dto;
    }

    public List<AuditSchedule> getAllAuditSchedulesByEmpId(Long id) {
        return auditScheduleDao.findByEmployeeIdAndDeletedAtIsNull(id);
    }

    public ResponseEntity<Long> count() {
        return ResponseEntity.status(HttpStatus.OK).body(auditScheduleDao.countByDeletedAtIsNull());
    }


    public Map<YearMonth, List<AuditSchedule>> getPreviousAuditsByMonth() {
        List<AuditSchedule> audits = auditScheduleDao.findPreviousAudits();
        return audits.stream()
                .collect(Collectors.groupingBy(audit -> YearMonth.from(audit.getAuditDate())));
    }

}
