package com.ahgg.erp.hrms.service;

import com.ahgg.erp.hrms.dao.LeaveRequestDao;
import com.ahgg.erp.hrms.dao.EmployeeDao;
import com.ahgg.erp.hrms.dao.LeaveTypeDao;
import com.ahgg.erp.hrms.dto.LeaveRequestDto;
import com.ahgg.erp.hrms.model.LeaveRequest;
import com.ahgg.erp.hrms.model.Employee;
import com.ahgg.erp.hrms.model.LeaveType;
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
public class LeaveRequestService {

    @Autowired
    private LeaveRequestDao leaveRequestDao;

    @Autowired
    private EmployeeDao employeeDao;

    @Autowired
    private LeaveTypeDao leaveTypeDao;

    public ResponseEntity<LeaveRequestDto> createLeaveRequest(LeaveRequestDto dto) {
        LeaveRequest leaveRequest = new LeaveRequest();
        try {
            Employee employee = employeeDao.findByIdAndDeletedAtIsNull(dto.getEmployeeId())
                    .orElseThrow(RuntimeException::new);
            leaveRequest.setEmployee(employee);

            LeaveType leaveType = leaveTypeDao.findByIdAndDeletedAtIsNull(dto.getLeaveTypeId())
                    .orElseThrow(RuntimeException::new);
            leaveRequest.setLeaveType(leaveType);
        } catch (Exception e) {
            System.out.println("Employee or LeaveType not found or soft deleted.");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        BeanUtils.copyProperties(dto, leaveRequest, "id", "employee", "leaveType");
        LeaveRequest createdLeaveRequest = leaveRequestDao.save(leaveRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(convertToDto(createdLeaveRequest));
    }

    public ResponseEntity<List<LeaveRequestDto>> readAllLeaveRequests() {
        List<LeaveRequest> leaveRequests = leaveRequestDao.findByDeletedAtIsNull();
        List<LeaveRequestDto> dtos = leaveRequests.stream().map(this::convertToDto).collect(Collectors.toList());
        return ResponseEntity.status(HttpStatus.OK).body(dtos);
    }

    public ResponseEntity<LeaveRequestDto> readLeaveRequest(Long id) {
        try {
            LeaveRequest leaveRequest = leaveRequestDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(RuntimeException::new);
            return ResponseEntity.status(HttpStatus.OK).body(convertToDto(leaveRequest));
        } catch (RuntimeException e) {
            System.out.println("LeaveRequest not found for Id :" + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    public ResponseEntity<LeaveRequestDto> updateLeaveRequest(Long id, LeaveRequestDto dto) {
        try {
            LeaveRequest leaveRequest = leaveRequestDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(RuntimeException::new);
            BeanUtils.copyProperties(dto, leaveRequest, "id", "createdBy", "createdAt", "employee", "leaveType");
            LeaveRequest updatedLeaveRequest = leaveRequestDao.save(leaveRequest);
            return ResponseEntity.status(HttpStatus.OK).body(convertToDto(updatedLeaveRequest));
        } catch (RuntimeException e) {
            System.out.println("LeaveRequest not found for Id :" + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    @Transactional
    public ResponseEntity<LeaveRequestDto> softDeleteLeaveRequest(Long id) {
        try {
            LeaveRequest leaveRequest = leaveRequestDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(RuntimeException::new);
            leaveRequest.setDeletedAt(LocalDateTime.now());
            LeaveRequest deletedLeaveRequest = leaveRequestDao.save(leaveRequest);
            System.out.println("Deleted Leave request : " + deletedLeaveRequest);
            return ResponseEntity.status(HttpStatus.OK).body(convertToDto(deletedLeaveRequest));
        } catch (RuntimeException e) {
            System.out.println("LeaveRequest not found for Id :" + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    private LeaveRequestDto convertToDto(LeaveRequest leaveRequest) {
        LeaveRequestDto dto = new LeaveRequestDto();
        dto.setId(leaveRequest.getId());
        dto.setEmployeeId(leaveRequest.getEmployee().getId());
        dto.setEmployeeName(leaveRequest.getEmployee().getName());
        dto.setLeaveTypeId(leaveRequest.getLeaveType().getId());
        dto.setLeaveTypeName(leaveRequest.getLeaveType().getName());
        dto.setStartDate(leaveRequest.getStartDate());
        dto.setEndDate(leaveRequest.getEndDate());
        dto.setDescription(leaveRequest.getDescription());
        dto.setStatus(leaveRequest.getStatus());
        dto.setValidFrom(leaveRequest.getValidFrom());
        dto.setValidTill(leaveRequest.getValidTill());
        dto.setCreatedAt(leaveRequest.getCreatedAt());
        dto.setUpdatedAt(leaveRequest.getUpdatedAt());
        dto.setCreatedBy(leaveRequest.getCreatedBy());
        dto.setModifiedBy(leaveRequest.getModifiedBy());
        dto.setDeletedAt(leaveRequest.getDeletedAt());
        dto.setVersion(leaveRequest.getVersion());
        return dto;
    }

    public List<LeaveRequest> getAllLRByEmployeeId(Long id) {
        return leaveRequestDao.findByEmployeeIdAndDeletedAtIsNull(id);
    }

    public List<LeaveRequest> getAllLRByLTid(Long id) {
        return leaveRequestDao.findByLeaveRequestIdAndDeletedAtIsNull(id);
    }
}
