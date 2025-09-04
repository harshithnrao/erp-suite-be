package com.ahgg.erp.hrms.service;

import com.ahgg.erp.hrms.dao.AttendanceDao;
import com.ahgg.erp.hrms.dao.EmployeeDao;
import com.ahgg.erp.hrms.dto.AttendanceDto;
import com.ahgg.erp.hrms.model.Attendance;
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
public class AttendanceService {

    @Autowired
    private AttendanceDao attendanceDao;

    @Autowired
    private EmployeeDao employeeDao;

    public ResponseEntity<AttendanceDto> createAttendance(AttendanceDto dto) {
        Attendance attendance = new Attendance();
        try {
            Employee employee = employeeDao.findByIdAndDeletedAtIsNull(dto.getEmployeeId())
                    .orElseThrow(RuntimeException::new);
            attendance.setEmployee(employee);
        } catch (Exception e) {
            System.out.println("Employee not found or soft deleted: " + dto.getEmployeeId());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        BeanUtils.copyProperties(dto, attendance, "id", "employee");
        Attendance createdAttendance = attendanceDao.save(attendance);
        return ResponseEntity.status(HttpStatus.CREATED).body(convertToDto(createdAttendance));
    }

    public ResponseEntity<List<AttendanceDto>> readAllAttendances() {
        List<Attendance> attendances = attendanceDao.findByDeletedAtIsNull();
        List<AttendanceDto> dtos = attendances.stream().map(this::convertToDto).collect(Collectors.toList());
        return ResponseEntity.status(HttpStatus.OK).body(dtos);
    }

    public ResponseEntity<AttendanceDto> readAttendance(Long id) {
        try {
            Attendance attendance = attendanceDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(RuntimeException::new);
            return ResponseEntity.status(HttpStatus.OK).body(convertToDto(attendance));
        } catch (RuntimeException e) {
            System.out.println("Attendance not found for Id :" + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    public ResponseEntity<AttendanceDto> updateAttendance(Long id, AttendanceDto dto) {
        try {
            Attendance attendance = attendanceDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(RuntimeException::new);
            BeanUtils.copyProperties(dto, attendance, "id", "createdBy", "createdAt", "employee");
            Attendance updatedAttendance = attendanceDao.save(attendance);
            return ResponseEntity.status(HttpStatus.OK).body(convertToDto(updatedAttendance));
        } catch (RuntimeException e) {
            System.out.println("Attendance not found for Id :" + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    @Transactional
    public ResponseEntity<AttendanceDto> softDeleteAttendance(Long id) {
        try {
            Attendance attendance = attendanceDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(RuntimeException::new);
            attendance.setDeletedAt(LocalDateTime.now());
            Attendance deletedAttendance = attendanceDao.save(attendance);
            return ResponseEntity.status(HttpStatus.OK).body(convertToDto(deletedAttendance));
        } catch (RuntimeException e) {
            System.out.println("Attendance not found for Id :" + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    private AttendanceDto convertToDto(Attendance attendance) {
        AttendanceDto dto = new AttendanceDto();
        dto.setId(attendance.getId());
        dto.setEmployeeId(attendance.getEmployee().getId());
        dto.setEmployeeName(attendance.getEmployee().getName());
        dto.setAttendanceDate(attendance.getAttendanceDate());
        dto.setStatus(attendance.getStatus());
        dto.setInTime(attendance.getInTime());
        dto.setOutTime(attendance.getOutTime());
        dto.setLocation(attendance.getLocation());
        dto.setValidFrom(attendance.getValidFrom());
        dto.setValidTill(attendance.getValidTill());
        dto.setCreatedAt(attendance.getCreatedAt());
        dto.setUpdatedAt(attendance.getUpdatedAt());
        dto.setCreatedBy(attendance.getCreatedBy());
        dto.setModifiedBy(attendance.getModifiedBy());
        dto.setDeletedAt(attendance.getDeletedAt());
        dto.setVersion(attendance.getVersion());
        return dto;
    }

    public List<Attendance> getAllAttendenceByEmpId(Long id) {
        return attendanceDao.findByEmployeeIdAndDeletedAtIsNull(id);
    }
    public Long getTodayAttendanceCount() {
        return attendanceDao.countTodayAttendance();
    }


}
