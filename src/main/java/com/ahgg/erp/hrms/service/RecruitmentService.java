package com.ahgg.erp.hrms.service;

import com.ahgg.erp.hrms.dao.RecruitmentDao;
import com.ahgg.erp.hrms.dao.DepartmentDao;
import com.ahgg.erp.hrms.dto.RecruitmentDto;
import com.ahgg.erp.hrms.model.Recruitment;
import com.ahgg.erp.hrms.model.Department;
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
public class RecruitmentService {

    @Autowired
    private RecruitmentDao recruitmentDao;

    @Autowired
    private DepartmentDao departmentDao;

    public ResponseEntity<RecruitmentDto> createRecruitment(RecruitmentDto dto) {
        Recruitment recruitment = new Recruitment();
        try {
            Department department = departmentDao.findByIdAndDeletedAtIsNull(dto.getDepartmentId())
                    .orElseThrow(RuntimeException::new);
            recruitment.setDepartment(department);
        } catch (Exception e) {
            System.out.println("Department not found or soft deleted: " + dto.getDepartmentId());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        BeanUtils.copyProperties(dto, recruitment, "id", "department");
        Recruitment createdRecruitment = recruitmentDao.save(recruitment);
        return ResponseEntity.status(HttpStatus.CREATED).body(convertToDto(createdRecruitment));
    }

    public ResponseEntity<List<RecruitmentDto>> readAllRecruitments() {
        List<Recruitment> recruitments = recruitmentDao.findByDeletedAtIsNull();
        List<RecruitmentDto> dtos = recruitments.stream().map(this::convertToDto).collect(Collectors.toList());
        return ResponseEntity.status(HttpStatus.OK).body(dtos);
    }

    public ResponseEntity<RecruitmentDto> readRecruitment(Long id) {
        try {
            Recruitment recruitment = recruitmentDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(RuntimeException::new);
            return ResponseEntity.status(HttpStatus.OK).body(convertToDto(recruitment));
        } catch (RuntimeException e) {
            System.out.println("Recruitment not found for Id :" + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    public ResponseEntity<RecruitmentDto> updateRecruitment(Long id, RecruitmentDto dto) {
        try {
            Recruitment recruitment = recruitmentDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(RuntimeException::new);
            BeanUtils.copyProperties(dto, recruitment, "id", "createdBy", "createdAt", "department");
            Recruitment updatedRecruitment = recruitmentDao.save(recruitment);
            return ResponseEntity.status(HttpStatus.OK).body(convertToDto(updatedRecruitment));
        } catch (RuntimeException e) {
            System.out.println("Recruitment not found for Id :" + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    @Transactional
    public ResponseEntity<RecruitmentDto> softDeleteRecruitment(Long id) {
        try {
            Recruitment recruitment = recruitmentDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(RuntimeException::new);
            recruitment.setDeletedAt(LocalDateTime.now());
            Recruitment deletedRecruitment = recruitmentDao.save(recruitment);
            return ResponseEntity.status(HttpStatus.OK).body(convertToDto(deletedRecruitment));
        } catch (RuntimeException e) {
            System.out.println("Recruitment not found for Id :" + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    private RecruitmentDto convertToDto(Recruitment recruitment) {
        RecruitmentDto dto = new RecruitmentDto();
        dto.setId(recruitment.getId());
        dto.setPositionTitle(recruitment.getPositionTitle());
        dto.setDepartmentId(recruitment.getDepartment().getId());
        dto.setDepartmentName(recruitment.getDepartment().getName());
        dto.setDatePosted(recruitment.getDatePosted());
        dto.setStatus(recruitment.getStatus());
        dto.setValidFrom(recruitment.getValidFrom());
        dto.setValidTill(recruitment.getValidTill());
        dto.setCreatedAt(recruitment.getCreatedAt());
        dto.setUpdatedAt(recruitment.getUpdatedAt());
        dto.setCreatedBy(recruitment.getCreatedBy());
        dto.setModifiedBy(recruitment.getModifiedBy());
        dto.setDeletedAt(recruitment.getDeletedAt());
        dto.setVersion(recruitment.getVersion());
        return dto;
    }

    public List<Recruitment> getAllRecruitmentsByDepartmentId(Long id) {
        return recruitmentDao.findByDepartmentIdAndDeletedAtIsNull(id);
    }
}
