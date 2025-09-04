package com.ahgg.erp.fin.service;

import com.ahgg.erp.fin.dao.GeneralLedgerDao;
import com.ahgg.erp.fin.dto.GeneralLedgerDto;
import com.ahgg.erp.fin.model.GeneralLedger;
import jakarta.transaction.Transactional;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class GeneralLedgerService {

    @Autowired
    private GeneralLedgerDao generalLedgerDao;

    public ResponseEntity<GeneralLedgerDto> createGeneralLedger(GeneralLedgerDto dto) {
        GeneralLedger generalLedger = new GeneralLedger();
        BeanUtils.copyProperties(dto, generalLedger, "id");
        GeneralLedger createdGeneralLedger = generalLedgerDao.save(generalLedger);
        System.out.println("Created GeneralLedger: " + createdGeneralLedger);
        return ResponseEntity.status(HttpStatus.CREATED).body(convertToDto(createdGeneralLedger));
    }

    private GeneralLedgerDto convertToDto(GeneralLedger generalLedger) {
        GeneralLedgerDto dto = new GeneralLedgerDto();
        BeanUtils.copyProperties(generalLedger, dto);
        return dto;
    }

    public ResponseEntity<List<GeneralLedgerDto>> getAllGeneralLedgers() {
        List<GeneralLedgerDto> generalLedgers = generalLedgerDao.findByDeletedAtIsNull().stream()
                .map(this::convertToDto)
                .toList();
        System.out.println("GeneralLedgers: " + generalLedgers);
        return ResponseEntity.status(HttpStatus.OK).body(generalLedgers);
    }

    public ResponseEntity<GeneralLedgerDto> getGeneralLedgerById(Long id) {
        try {
            GeneralLedger generalLedger = generalLedgerDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(() -> new RuntimeException("GeneralLedger Not Found: " + id));
            System.out.println("GeneralLedger: " + generalLedger);
            return ResponseEntity.status(HttpStatus.OK).body(convertToDto(generalLedger));
        } catch (RuntimeException e) {
            System.out.println("GeneralLedger Not Found: " + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    public ResponseEntity<GeneralLedgerDto> updateGeneralLedger(Long id, GeneralLedgerDto dto) {
        try {
            GeneralLedger generalLedger = generalLedgerDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(() -> new RuntimeException("GeneralLedger Not Found: " + id));
            BeanUtils.copyProperties(dto, generalLedger, "id", "createdAt", "createdBy");
            GeneralLedgerDto updatedGeneralLedger = convertToDto(generalLedgerDao.save(generalLedger));
            System.out.println("Updated GeneralLedger: " + updatedGeneralLedger);
            return ResponseEntity.status(HttpStatus.OK).body(updatedGeneralLedger);
        } catch (RuntimeException e) {
            System.out.println("GeneralLedger Not Found: " + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    @Transactional
    public ResponseEntity<GeneralLedgerDto> softDeleteGeneralLedger(Long id) {
        try {
            GeneralLedger generalLedger = generalLedgerDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(() -> new RuntimeException("GeneralLedger Not Found: " + id));
            generalLedger.setDeletedAt(LocalDateTime.now());
            GeneralLedger deletedGeneralLedger = generalLedgerDao.save(generalLedger);
            System.out.println("Deleted GeneralLedger: " + deletedGeneralLedger);
            return ResponseEntity.status(HttpStatus.OK).body(convertToDto(deletedGeneralLedger));
        } catch (RuntimeException e) {
            System.out.println("GeneralLedger Not Found: " + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    public ResponseEntity<Long> count() {
        return ResponseEntity.status(HttpStatus.OK).body(generalLedgerDao.countByDeletedAtIsNull());
    }
}
