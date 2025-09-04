package com.ahgg.erp.scm.service;

import com.ahgg.erp.scm.dao.LogisticDao;
import com.ahgg.erp.scm.dao.LogisticDetailDao;
import com.ahgg.erp.scm.dto.LogisticDetailDto;
import com.ahgg.erp.scm.model.Logistic;
import com.ahgg.erp.scm.model.LogisticDetail;
import jakarta.transaction.Transactional;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;


@Service
public class LogisticDetailService {
    @Autowired
    LogisticDetailDao logisticDetailDao;

    @Autowired
    LogisticDao logisticDao;

    public ResponseEntity<LogisticDetailDto> createLogisticDetail(LogisticDetailDto dto) {
        LogisticDetail logisticDetail = new LogisticDetail();
        try {
            Logistic logistic = logisticDao.findByIdAndDeletedAtIsNull(dto.getLogisticId())
                    .orElseThrow(RuntimeException::new);
            logisticDetail.setLogistic(logistic);
        } catch (RuntimeException e) {
            System.out.println("Logistic Not Found For Id : " + dto.getLogisticId());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        BeanUtils.copyProperties(dto, logisticDetail, "id", "logistic");
        LogisticDetail createdLD = logisticDetailDao.save(logisticDetail);
        System.out.println("Created Logistic : " + createdLD);
        return ResponseEntity.status(HttpStatus.CREATED).body(convertToDto(createdLD));
    }

    private LogisticDetailDto convertToDto(LogisticDetail detail) {
        LogisticDetailDto dto = new LogisticDetailDto();
        dto.setId(detail.getId());
        dto.setLogisticId(detail.getLogistic().getId());
        dto.setLogisticItemCode(detail.getLogistic().getItem().getCode());
        dto.setAdditionalDataKey(detail.getAdditionalDataKey());
        dto.setAdditionalDataValue(detail.getAdditionalDataValue());
        dto.setValidFrom(detail.getValidFrom());
        dto.setValidTill(detail.getValidTill());
        dto.setCreatedAt(detail.getCreatedAt());
        dto.setUpdatedAt(detail.getUpdatedAt());
        dto.setCreatedBy(detail.getCreatedBy());
        dto.setModifiedBy(detail.getModifiedBy());
        dto.setDeletedAt(detail.getDeletedAt());
        dto.setVersion(detail.getVersion());
        return dto;
    }

    public ResponseEntity<List<LogisticDetailDto>> getAllLogisticDetails() {
        List<LogisticDetailDto> logisticDetails = logisticDetailDao.findByDeletedAtIsNull().stream()
                .map(this::convertToDto)
                .toList();
        System.out.println("Logistic Details: " + logisticDetails);
        return ResponseEntity.status(HttpStatus.OK).body(logisticDetails);
    }

    public ResponseEntity<LogisticDetailDto> getLogisticDetailById(Long id) {
        try {
            LogisticDetail logisticDetail = logisticDetailDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(RuntimeException::new);
            System.out.println("LogisticDetail : " + logisticDetail);
            return ResponseEntity.status(HttpStatus.OK).body(convertToDto(logisticDetail));
        } catch (RuntimeException e) {
            System.out.println("LogisticDetail Not Found : " + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    public ResponseEntity<LogisticDetailDto> updateLogisticDetail(Long id, LogisticDetailDto logisticDetailDto) {
        try {
            LogisticDetail lD = logisticDetailDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(RuntimeException::new);
            BeanUtils.copyProperties(logisticDetailDto, lD, "id", "createdBy", "createdAt");
            LogisticDetailDto updatedLD = convertToDto(logisticDetailDao.save(lD));
            System.out.println("Updated LogisticDetail : " + updatedLD);
            return ResponseEntity.status(HttpStatus.OK).body(updatedLD);
        } catch (RuntimeException e) {
            System.out.println("LogisticDetail Not Found : " + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
    @Transactional
    public ResponseEntity<LogisticDetailDto> softDeleteLogisticDetail(Long id) {
        try {
            LogisticDetail lD = logisticDetailDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(RuntimeException::new);
            lD.setDeletedAt(LocalDateTime.now());
            LogisticDetail deletedLD = logisticDetailDao.save(lD);
            System.out.println("Deleted Logistic Detail: " + deletedLD);
            return ResponseEntity.status(HttpStatus.OK).body(convertToDto(deletedLD));
        } catch (RuntimeException e) {
            System.out.println("LogisticDetail Not Found : " + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    public List<LogisticDetail> getAllLDByLogisticId(Long id) {
        return logisticDetailDao.findByLogisticIdAndDeletedAtIsNull(id);
    }
}
