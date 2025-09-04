package com.ahgg.erp.hrms.service;

import com.ahgg.erp.hrms.dao.HierarchyDao;
import com.ahgg.erp.hrms.dto.HierarchyDto;
import com.ahgg.erp.hrms.model.Hierarchy;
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
public class HierarchyService {

    @Autowired
    private HierarchyDao hierarchyDao;

    public ResponseEntity<HierarchyDto> createHierarchy(HierarchyDto dto) {
        Hierarchy hierarchy = new Hierarchy();
        BeanUtils.copyProperties(dto, hierarchy, "id");
        Hierarchy createdHierarchy = hierarchyDao.save(hierarchy);
        return ResponseEntity.status(HttpStatus.CREATED).body(convertToDto(createdHierarchy));
    }

    public ResponseEntity<List<HierarchyDto>> readAllHierarchies() {
        List<Hierarchy> hierarchies = hierarchyDao.findByDeletedAtIsNull();
        List<HierarchyDto> dtos = hierarchies.stream().map(this::convertToDto).collect(Collectors.toList());
        return ResponseEntity.status(HttpStatus.OK).body(dtos);
    }

    public ResponseEntity<HierarchyDto> readHierarchy(Long id) {
        try {
            Hierarchy hierarchy = hierarchyDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(RuntimeException::new);
            return ResponseEntity.status(HttpStatus.OK).body(convertToDto(hierarchy));
        } catch (RuntimeException e) {
            System.out.println("Hierarchy not found for Id :" + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    public ResponseEntity<HierarchyDto> updateHierarchy(Long id, HierarchyDto dto) {
        try {
            Hierarchy hierarchy = hierarchyDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(RuntimeException::new);
            BeanUtils.copyProperties(dto, hierarchy, "id", "createdBy", "createdAt");
            Hierarchy updatedHierarchy = hierarchyDao.save(hierarchy);
            return ResponseEntity.status(HttpStatus.OK).body(convertToDto(updatedHierarchy));
        } catch (RuntimeException e) {
            System.out.println("Hierarchy not found for Id :" + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    @Transactional
    public ResponseEntity<HierarchyDto> softDeleteHierarchy(Long id) {
        try {
            Hierarchy hierarchy = hierarchyDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(RuntimeException::new);
            hierarchy.setDeletedAt(LocalDateTime.now());
            Hierarchy deletedHierarchy = hierarchyDao.save(hierarchy);
            return ResponseEntity.status(HttpStatus.OK).body(convertToDto(deletedHierarchy));
        } catch (RuntimeException e) {
            System.out.println("Hierarchy not found for Id :" + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    private HierarchyDto convertToDto(Hierarchy hierarchy) {
        HierarchyDto dto = new HierarchyDto();
        dto.setId(hierarchy.getId());
        dto.setPositionName(hierarchy.getPositionName());
        dto.setSeniorPositionName(hierarchy.getSeniorPositionName());
        dto.setBasePay(hierarchy.getBasePay());
        dto.setValidFrom(hierarchy.getValidFrom());
        dto.setValidTill(hierarchy.getValidTill());
        dto.setCreatedAt(hierarchy.getCreatedAt());
        dto.setUpdatedAt(hierarchy.getUpdatedAt());
        dto.setCreatedBy(hierarchy.getCreatedBy());
        dto.setModifiedBy(hierarchy.getModifiedBy());
        dto.setDeletedAt(hierarchy.getDeletedAt());
        dto.setVersion(hierarchy.getVersion());
        return dto;
    }
}
