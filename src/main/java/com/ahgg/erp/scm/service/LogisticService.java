package com.ahgg.erp.scm.service;

import com.ahgg.erp.scm.dao.LogisticDao;
import com.ahgg.erp.scm.dao.VendorDao;
import com.ahgg.erp.scm.dao.DistributionCenterDao;
import com.ahgg.erp.scm.dao.ItemDao;
import com.ahgg.erp.scm.dto.LogisticDto;
import com.ahgg.erp.scm.model.*;
import jakarta.transaction.Transactional;
import lombok.extern.java.Log;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class LogisticService {

    @Autowired
    private LogisticDao logisticDao;

    @Autowired
    private VendorDao vendorDao;

    @Autowired
    private DistributionCenterDao distributionCenterDao;

    @Autowired
    private ItemDao itemDao;

    @Autowired
    private LogisticDetailService logisticDetailService;

    public Long getCountOfAllLogistic() {
        return logisticDao.countAllLogistic();
    }
    public Double getTotalPriceOfLogistic() {
        return logisticDao.calculateTotalPriceOfLogistic();
    }


    public ResponseEntity<LogisticDto> createLogistic(LogisticDto dto) {
        Logistic logistic = new Logistic();
        try {
            Item item = itemDao.findByCodeAndDeletedAtIsNull(dto.getItemCode())
                    .orElseThrow(RuntimeException::new);
            logistic.setItem(item);
        } catch (Exception e) {
            System.out.println("Item not found or softDeleted: " + dto.getItemCode());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        try {
            Vendor vendor = vendorDao.findByIdAndDeletedAtIsNull(dto.getVendorId())
                    .orElseThrow(RuntimeException::new);
            logistic.setVendor(vendor);
        } catch (RuntimeException e) {
            System.out.println("Vendor not found or soft deleted: " + dto.getVendorId());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        try {
            DistributionCenter distributionCenter = distributionCenterDao.findByIdAndDeletedAtIsNull(dto.getDistributionCenterId())
                    .orElseThrow(RuntimeException::new);
            logistic.setDistributionCenter(distributionCenter);
        } catch (RuntimeException e) {
            System.out.println("Distribution Center not found or soft deleted: " + dto.getDistributionCenterId());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        BeanUtils.copyProperties(dto, logistic, "id", "vendor", "distributionCenter", "item");
        Logistic createdLogistic = logisticDao.save(logistic);
        System.out.println("Created Logistic: " + createdLogistic);
        return ResponseEntity.status(HttpStatus.CREATED).body(convertToDto(createdLogistic));
    }

    public ResponseEntity<List<LogisticDto>> readAllLogistics() {
        List<Logistic> logistics = logisticDao.findByDeletedAtIsNull();
        List<LogisticDto> dtoList = logistics.stream().map(this::convertToDto).collect(Collectors.toList());
        System.out.println("List of Logistics: " + dtoList);
        return ResponseEntity.ok(dtoList);
    }

    public ResponseEntity<LogisticDto> readLogistic(Long id) {
        try {
            Logistic logistic = logisticDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(RuntimeException::new);
            System.out.println("read Logistic: " + logistic);
            return ResponseEntity.status(HttpStatus.OK).body(convertToDto(logistic));
        } catch (RuntimeException e) {
            System.out.println("Logistic not found or soft deleted: " + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    public ResponseEntity<LogisticDto> updateLogistic(Long id, LogisticDto logisticDto) {
        try {
            Logistic logistic = logisticDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(RuntimeException::new);
            BeanUtils.copyProperties(logisticDto, logistic, "id", "createdBy", "createdAt");
            Logistic updatedLogistic = logisticDao.save(logistic);
            System.out.println("Updated Logistic: " + updatedLogistic);
            return ResponseEntity.status(HttpStatus.OK).body(convertToDto(updatedLogistic));
        } catch (RuntimeException e) {
            System.out.println("Logistic not found or soft deleted: " + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }


    @Transactional
    public ResponseEntity<LogisticDto> softDeleteLogistic(Long id) {
        try {
            Logistic logistic = logisticDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(RuntimeException::new);
            logistic.setDeletedAt(LocalDateTime.now());
            Logistic deletedLogistic = logisticDao.save(logistic);
            System.out.println("Deleted Logistic: " + deletedLogistic);

            List<LogisticDetail> logisticDetails =logisticDetailService.getAllLDByLogisticId(id);
            logisticDetails.forEach(logisticDetail -> logisticDetailService.softDeleteLogisticDetail(logisticDetail.getId()));
            return ResponseEntity.status(HttpStatus.OK).body(convertToDto(deletedLogistic));
        } catch (RuntimeException e) {
            System.out.println("Logistic not found or soft deleted: " + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    private LogisticDto convertToDto(Logistic logistic) {
        LogisticDto dto = new LogisticDto();
        dto.setId(logistic.getId());
        dto.setVendorId(logistic.getVendor().getId());
        dto.setDistributionCenterId(logistic.getDistributionCenter().getId());
        dto.setVendorName(logistic.getVendor().getName());
        dto.setDistributionCenterName(logistic.getDistributionCenter().getName());
        dto.setItemCode(logistic.getItem().getCode());
        dto.setFromLocation(logistic.getFromLocation());
        dto.setPrice(logistic.getPrice());
        dto.setValidFrom(logistic.getValidFrom());
        dto.setValidTill(logistic.getValidTill());
        dto.setCreatedAt(logistic.getCreatedAt());
        dto.setUpdatedAt(logistic.getUpdatedAt());
        dto.setCreatedBy(logistic.getCreatedBy());
        dto.setModifiedBy(logistic.getModifiedBy());
        dto.setDeletedAt(logistic.getDeletedAt());
        dto.setVersion(logistic.getVersion());
        return dto;
    }

    public List<Logistic> getLogisticsByItemCode(String code) {
        return logisticDao.findByItemCodeAndDeletedAtIsNull(code);
    }

    public List<Logistic> getLogisticsByDSId(Long id) {
        return logisticDao.findByDistributionCenterIdAndDeletedAtIsNull(id);
    }

    public List<Logistic> getLogisticsByVendorId(Long id) {
        return logisticDao.findByVendorIdAndDeletedAtIsNull(id);
    }
}
