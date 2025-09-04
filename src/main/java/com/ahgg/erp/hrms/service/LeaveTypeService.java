package com.ahgg.erp.hrms.service;

import com.ahgg.erp.hrms.dao.LeaveTypeDao;
import com.ahgg.erp.hrms.dto.LeaveTypeDto;
import com.ahgg.erp.hrms.model.LeaveRequest;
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
public class LeaveTypeService {

    @Autowired
    private LeaveTypeDao leaveTypeDao;

    @Autowired
    private LeaveRequestService leaveRequestService;

    public ResponseEntity<LeaveTypeDto> createLeaveType(LeaveTypeDto dto) {
        LeaveType leaveType = new LeaveType();
        BeanUtils.copyProperties(dto, leaveType, "id");
        LeaveType createdLeaveType = leaveTypeDao.save(leaveType);
        return ResponseEntity.status(HttpStatus.CREATED).body(convertToDto(createdLeaveType));
    }

    public ResponseEntity<List<LeaveTypeDto>> readAllLeaveTypes() {
        List<LeaveType> leaveTypes = leaveTypeDao.findByDeletedAtIsNull();
        List<LeaveTypeDto> dtos = leaveTypes.stream().map(this::convertToDto).collect(Collectors.toList());
        return ResponseEntity.status(HttpStatus.OK).body(dtos);
    }

    public ResponseEntity<LeaveTypeDto> readLeaveType(Long id) {
        try {
            LeaveType leaveType = leaveTypeDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(RuntimeException::new);
            return ResponseEntity.status(HttpStatus.OK).body(convertToDto(leaveType));
        } catch (RuntimeException e) {
            System.out.println("LeaveType not found for Id :" + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    public ResponseEntity<LeaveTypeDto> updateLeaveType(Long id, LeaveTypeDto dto) {
        try {
            LeaveType leaveType = leaveTypeDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(RuntimeException::new);
            BeanUtils.copyProperties(dto, leaveType, "id", "createdBy", "createdAt");
            LeaveType updatedLeaveType = leaveTypeDao.save(leaveType);
            return ResponseEntity.status(HttpStatus.OK).body(convertToDto(updatedLeaveType));
        } catch (RuntimeException e) {
            System.out.println("LeaveType not found for Id :" + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    @Transactional
    public ResponseEntity<LeaveTypeDto> softDeleteLeaveType(Long id) {
        try {
            LeaveType leaveType = leaveTypeDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(RuntimeException::new);
            leaveType.setDeletedAt(LocalDateTime.now());
            LeaveType deletedLeaveType = leaveTypeDao.save(leaveType);

            List<LeaveRequest> leaveRequests=leaveRequestService.getAllLRByLTid(id);
            leaveRequests.forEach(leaveRequest -> leaveRequestService.softDeleteLeaveRequest(leaveRequest.getId()));

            return ResponseEntity.status(HttpStatus.OK).body(convertToDto(deletedLeaveType));
        } catch (RuntimeException e) {
            System.out.println("LeaveType not found for Id :" + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    private LeaveTypeDto convertToDto(LeaveType leaveType) {
        LeaveTypeDto dto = new LeaveTypeDto();
        dto.setId(leaveType.getId());
        dto.setName(leaveType.getName());
        dto.setDescription(leaveType.getDescription());
        dto.setValidFrom(leaveType.getValidFrom());
        dto.setValidTill(leaveType.getValidTill());
        dto.setCreatedAt(leaveType.getCreatedAt());
        dto.setUpdatedAt(leaveType.getUpdatedAt());
        dto.setCreatedBy(leaveType.getCreatedBy());
        dto.setModifiedBy(leaveType.getModifiedBy());
        dto.setDeletedAt(leaveType.getDeletedAt());
        dto.setVersion(leaveType.getVersion());
        return dto;
    }
}
