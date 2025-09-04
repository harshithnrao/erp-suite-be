package com.ahgg.erp.hrms.service;

import com.ahgg.erp.hrms.dao.LogDao;
import com.ahgg.erp.hrms.dao.EmployeeDao;
import com.ahgg.erp.hrms.dto.LogDto;
import com.ahgg.erp.hrms.model.Log;
import com.ahgg.erp.hrms.model.Employee;
import jakarta.transaction.Transactional;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class LogService {

    @Autowired
    private LogDao logDao;

    @Autowired
    private EmployeeDao employeeDao;

    public ResponseEntity<LogDto> createLog(LogDto dto) {
        Log log = new Log();
        try {
            Employee employee = employeeDao.findByIdAndDeletedAtIsNull(dto.getEmployeeId())
                    .orElseThrow(RuntimeException::new);
            log.setEmployee(employee);
        } catch (Exception e) {
            System.out.println("Employee not found or soft deleted: " + dto.getEmployeeId());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        BeanUtils.copyProperties(dto, log, "id", "employee");
        Log createdLog = logDao.save(log);
        return ResponseEntity.status(HttpStatus.CREATED).body(convertToDto(createdLog));
    }

    public ResponseEntity<List<LogDto>> readAllLogs() {
        List<Log> logs = logDao.findByDeletedAtIsNull();
        List<LogDto> dtos = logs.stream().map(this::convertToDto).collect(Collectors.toList());
        return ResponseEntity.status(HttpStatus.OK).body(dtos);
    }

    public ResponseEntity<LogDto> readLog(Long id) {
        try {
            Log log = logDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(RuntimeException::new);
            return ResponseEntity.status(HttpStatus.OK).body(convertToDto(log));
        } catch (RuntimeException e) {
            System.out.println("Log not found for Id :" + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    public ResponseEntity<LogDto> updateLog(Long id, LogDto dto) {
        try {
            Log log = logDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(RuntimeException::new);
            BeanUtils.copyProperties(dto, log, "id", "createdBy", "createdAt", "employee");
            Log updatedLog = logDao.save(log);
            return ResponseEntity.status(HttpStatus.OK).body(convertToDto(updatedLog));
        } catch (RuntimeException e) {
            System.out.println("Log not found for Id :" + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    @Transactional
    public ResponseEntity<LogDto> softDeleteLog(Long id) {
        try {
            Log log = logDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(RuntimeException::new);
            log.setDeletedAt(LocalDateTime.now());
            Log deletedLog = logDao.save(log);
            return ResponseEntity.status(HttpStatus.OK).body(convertToDto(deletedLog));
        } catch (RuntimeException e) {
            System.out.println("Log not found for Id :" + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    private LogDto convertToDto(Log log) {
        LogDto dto = new LogDto();
        dto.setId(log.getId());
        dto.setEmployeeId(log.getEmployee().getId());
        dto.setEmployeeName(log.getEmployee().getName());
        dto.setTitle(log.getTitle());
        dto.setTask(log.getTask());
        dto.setDescription(log.getDescription());
        dto.setValidFrom(log.getValidFrom());
        dto.setValidTill(log.getValidTill());
        dto.setCreatedAt(log.getCreatedAt());
        dto.setUpdatedAt(log.getUpdatedAt());
        dto.setCreatedBy(log.getCreatedBy());
        dto.setModifiedBy(log.getModifiedBy());
        dto.setDeletedAt(log.getDeletedAt());
        dto.setVersion(log.getVersion());
        return dto;
    }

    public List<Log> getAllLogByEmpId(Long id){                                           //service class
        return logDao.findByEmployeeIdAndDeletedAtIsNull(id);
    }
}
