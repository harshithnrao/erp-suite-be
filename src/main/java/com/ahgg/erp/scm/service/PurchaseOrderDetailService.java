package com.ahgg.erp.scm.service;


import com.ahgg.erp.scm.dao.PurchaseOrderDao;
import com.ahgg.erp.scm.dao.PurchaseOrderDetailDao;
import com.ahgg.erp.scm.dto.PurchaseOrderDetailDto;
import com.ahgg.erp.scm.model.PurchaseOrder;
import com.ahgg.erp.scm.model.PurchaseOrderDetail;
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
public class PurchaseOrderDetailService {

    @Autowired
    private PurchaseOrderDetailDao purchaseOrderDetailDao;

    @Autowired
    private PurchaseOrderDao purchaseOrderDao;

    public ResponseEntity<PurchaseOrderDetailDto> createPurchaseOrderDetail(PurchaseOrderDetailDto purchaseOrderDetailDto) {
        PurchaseOrderDetail purchaseOrderDetail = new PurchaseOrderDetail();
        try {
            PurchaseOrder purchaseOrder = purchaseOrderDao.findByIdAndDeletedAtIsNull(purchaseOrderDetailDto.getPurchaseOrderId())
                    .orElseThrow(RuntimeException::new);
            purchaseOrderDetail.setPurchaseOrder(purchaseOrder);
        } catch (RuntimeException e) {
            System.out.println("PurchaseOrder not found or soft deleted: " + purchaseOrderDetailDto.getPurchaseOrderId());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        BeanUtils.copyProperties(purchaseOrderDetailDto, purchaseOrderDetail, "id", "purchaseOrder");
        PurchaseOrderDetail createdPOD = purchaseOrderDetailDao.save(purchaseOrderDetail);
        System.out.println("purchase Order Detail: " + createdPOD);
        PurchaseOrderDetailDto savedDto = convertToPurchaseOrderDetailDto(createdPOD);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedDto);
    }

    public ResponseEntity<List<PurchaseOrderDetailDto>> readAllPurchaseOrderDetails() {
        List<PurchaseOrderDetailDto> details = purchaseOrderDetailDao.findByDeletedAtIsNull().stream()
                .map(this::convertToPurchaseOrderDetailDto)
                .collect(Collectors.toList());
        System.out.println("Purchase Order Detail: " + details);
        return ResponseEntity.status(HttpStatus.OK).body(details);
    }

    public ResponseEntity<PurchaseOrderDetailDto> readPurchaseOrderDetail(Long id) {
        try {
            PurchaseOrderDetail detail = purchaseOrderDetailDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(RuntimeException::new);
            System.out.println("Purchase Order Detail: " + detail);
            PurchaseOrderDetailDto dto = convertToPurchaseOrderDetailDto(detail);
            return ResponseEntity.status(HttpStatus.OK).body(dto);
        } catch (RuntimeException e) {
            System.out.println("PurchaseOrderDetail not found");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    public ResponseEntity<PurchaseOrderDetailDto> updatePurchaseOrderDetail(Long id, PurchaseOrderDetailDto dto) {
        try {
            PurchaseOrderDetail existingDetail = purchaseOrderDetailDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(RuntimeException::new);
            BeanUtils.copyProperties(dto, existingDetail, "id", "createdAt", "createdBy");
            PurchaseOrderDetail updatedDetail = purchaseOrderDetailDao.save(existingDetail);
            PurchaseOrderDetailDto updatedDto = convertToPurchaseOrderDetailDto(updatedDetail);
            System.out.println("Updated Purchase Order Detail: " + updatedDetail);
            return ResponseEntity.status(HttpStatus.OK).body(updatedDto);
        } catch (RuntimeException e) {
            System.out.println("PurchaseOrderDetail not found");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
    @Transactional
    public ResponseEntity<PurchaseOrderDetailDto> softDeletePurchaseOrderDetail(Long id) {
        try {
            PurchaseOrderDetail detail = purchaseOrderDetailDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(RuntimeException::new);
            detail.setDeletedAt(LocalDateTime.now());
            purchaseOrderDetailDao.save(detail);
            PurchaseOrderDetailDto dto = convertToPurchaseOrderDetailDto(detail);
            System.out.println("Soft Deleted Purchase Order Detail: " + detail);
            return ResponseEntity.status(HttpStatus.OK).body(dto);
        } catch (RuntimeException e) {
            System.out.println("PurchaseOrderDetail not found");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    private PurchaseOrderDetailDto convertToPurchaseOrderDetailDto(PurchaseOrderDetail detail) {
        PurchaseOrderDetailDto dto = new PurchaseOrderDetailDto();
        dto.setId(detail.getId());
        dto.setPurchaseOrderId(detail.getPurchaseOrder().getId());
        dto.setPurchaseOrderItemCode(detail.getPurchaseOrder().getItemCode().getCode());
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
}

