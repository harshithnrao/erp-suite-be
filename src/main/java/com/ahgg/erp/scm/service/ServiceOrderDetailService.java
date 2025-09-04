package com.ahgg.erp.scm.service;

import com.ahgg.erp.scm.dao.ServiceOrderDao;
import com.ahgg.erp.scm.dao.ServiceOrderDetailDao;
import com.ahgg.erp.scm.dto.ServiceOrderDetailDto;
import com.ahgg.erp.scm.model.ServiceOrder;
import com.ahgg.erp.scm.model.ServiceOrderDetail;
import jakarta.transaction.Transactional;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;


@Service
public class ServiceOrderDetailService {

    @Autowired
    private ServiceOrderDetailDao serviceOrderDetailDao;

    @Autowired
    private ServiceOrderDao serviceOrderDao;

    public ResponseEntity<ServiceOrderDetailDto> createServiceOrderDetail(ServiceOrderDetailDto dto) {
        ServiceOrderDetail detail = new ServiceOrderDetail();
        try {
            ServiceOrder serviceOrder = serviceOrderDao.findByIdAndDeletedAtIsNull(dto.getServiceOrderId())
                    .orElseThrow(RuntimeException::new);
            detail.setServiceOrder(serviceOrder);
        } catch (RuntimeException e) {
            System.out.println("Service Order not found or soft-deleted: " + dto.getServiceOrderId());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        BeanUtils.copyProperties(dto, detail, "id", "serviceOrder");
        ServiceOrderDetail savedSOD = serviceOrderDetailDao.save(detail);
        System.out.println("Created ServiceOrderDetail: " + savedSOD);
        ServiceOrderDetailDto savedDto = convertToDto(savedSOD);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedDto);
    }

    public ResponseEntity<List<ServiceOrderDetailDto>> readAllServiceOrderDetails() {
        List<ServiceOrderDetailDto> details = serviceOrderDetailDao.findByDeletedAtIsNull().stream()
                .map(this::convertToDto)
                .toList();
        System.out.println("List of ServiceOrderDetails: " + details);
        return ResponseEntity.status(HttpStatus.OK).body(details);
    }

    public ResponseEntity<ServiceOrderDetailDto> readServiceOrderDetail(Long id) {
        try {
            ServiceOrderDetail detail = serviceOrderDetailDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(RuntimeException::new);
            ServiceOrderDetailDto dto = convertToDto(detail);
            return ResponseEntity.status(HttpStatus.OK).body(dto);
        } catch (RuntimeException e) {
            System.out.println("Service Order Detail not found");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    public ResponseEntity<ServiceOrderDetailDto> updateServiceOrderDetail(Long id, ServiceOrderDetailDto dto) {
        try {
            ServiceOrderDetail existingDetail = serviceOrderDetailDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(RuntimeException::new);
            BeanUtils.copyProperties(dto, existingDetail, "id", "createdAt", "createdBy");
            serviceOrderDetailDao.save(existingDetail);
            System.out.println("Updated ServiceOrderDetail: " + existingDetail);
            ServiceOrderDetailDto updatedDto = convertToDto(existingDetail);
            return ResponseEntity.status(HttpStatus.OK).body(updatedDto);
        } catch (RuntimeException e) {
            System.out.println("Service Order Detail not found");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
    @Transactional
    public ResponseEntity<ServiceOrderDetailDto> softDeleteServiceOrderDetail(Long id) {
        try {
            ServiceOrderDetail detail = serviceOrderDetailDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(RuntimeException::new);
            detail.setDeletedAt(LocalDateTime.now());
            serviceOrderDetailDao.save(detail);
            System.out.println("Soft deleted ServiceOrderDetail: " + detail);
            ServiceOrderDetailDto dto = convertToDto(detail);
            return ResponseEntity.status(HttpStatus.OK).body(dto);
        } catch (RuntimeException e) {
            System.out.println("Service Order Detail not found");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    private ServiceOrderDetailDto convertToDto(ServiceOrderDetail detail) {
        ServiceOrderDetailDto dto = new ServiceOrderDetailDto();
        dto.setId(detail.getId());
        dto.setServiceOrderId(detail.getServiceOrder().getId());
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

    public List<ServiceOrderDetail> getAllSODsBySOId(Long id) {
        return serviceOrderDetailDao.findByServiceOrderIdAndDeletedAtIsNull(id);
    }

}
