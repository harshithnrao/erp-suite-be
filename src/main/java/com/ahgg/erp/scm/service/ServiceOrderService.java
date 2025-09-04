package com.ahgg.erp.scm.service;

import com.ahgg.erp.fin.model.APSOTransaction;
import com.ahgg.erp.fin.service.APSOTransactionService;
import com.ahgg.erp.scm.dao.ServiceOrderDao;
import com.ahgg.erp.scm.dao.ItemDao;
import com.ahgg.erp.scm.dao.VendorDao;
import com.ahgg.erp.scm.dao.ServiceOrderTypeDao;
import com.ahgg.erp.scm.dto.ServiceOrderDto;
import com.ahgg.erp.scm.model.*;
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
public class ServiceOrderService {

    @Autowired
    private ServiceOrderDao serviceOrderDao;

    @Autowired
    private ItemDao itemDao;

    @Autowired
    private VendorDao vendorDao;

    @Autowired
    private ServiceOrderTypeDao serviceOrderTypeDao;

    @Autowired
    private ServiceOrderDetailService serviceOrderDetailService;

    @Autowired
    private APSOTransactionService apsoTransactionService;

    public ResponseEntity<ServiceOrderDto> createServiceOrder(ServiceOrderDto dto) {
        ServiceOrder serviceOrder = new ServiceOrder();
        try {
            Item item = itemDao.findByCodeAndDeletedAtIsNull(dto.getItemCode())
                    .orElseThrow(RuntimeException::new);
            serviceOrder.setItem(item);
        } catch (Exception e) {
            System.out.println("Item not found or softDeleted: " + dto.getItemCode());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        try {
            Vendor vendor = vendorDao.findByIdAndDeletedAtIsNull(dto.getVendorId())
                    .orElseThrow(RuntimeException::new);
            serviceOrder.setVendor(vendor);
        } catch (RuntimeException e) {
            System.out.println("Vendor not found or soft deleted: " + dto.getVendorId());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        try {
            ServiceOrderType serviceOrderType = serviceOrderTypeDao.findByIdAndDeletedAtIsNull(dto.getServiceOrderTypeId())
                    .orElseThrow(RuntimeException::new);
            serviceOrder.setServiceOrderType(serviceOrderType);
        } catch (RuntimeException e) {
            System.out.println("Service Order Type not found or soft deleted: " + dto.getServiceOrderTypeId());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        BeanUtils.copyProperties(dto, serviceOrder, "id", "vendor", "item", "serviceOrderType");
        ServiceOrder createdSO = serviceOrderDao.save(serviceOrder);
        System.out.println("Created ServiceOrder: " + createdSO);
        return ResponseEntity.status(HttpStatus.CREATED).body(convertToDto(serviceOrder));
    }

    public ResponseEntity<List<ServiceOrderDto>> readAllServiceOrders() {
        List<ServiceOrder> serviceOrders = serviceOrderDao.findByDeletedAtIsNull();
        List<ServiceOrderDto> dtos = serviceOrders.stream().map(this::convertToDto).collect(Collectors.toList());
        System.out.println("List of ServiceOrders: " + dtos);
        return ResponseEntity.status(HttpStatus.OK).body(dtos);
    }

    public ResponseEntity<ServiceOrderDto> readServiceOrder(Long id) {
        try {
            ServiceOrder SO = serviceOrderDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(RuntimeException::new);
            System.out.println("Service Order: " + SO);
            ServiceOrderDto SOd = convertToDto(SO);
            return ResponseEntity.status(HttpStatus.OK).body(SOd);
        } catch (RuntimeException e) {
            System.out.println("Service Order not found for Id: " + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    public ResponseEntity<ServiceOrderDto> updateServiceOrder(Long id, ServiceOrderDto dto) {
        try {
            ServiceOrder SO = serviceOrderDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(RuntimeException::new);
            BeanUtils.copyProperties(dto, SO, "id", "createdBy", "createdAt");
            ServiceOrder upSO = serviceOrderDao.save(SO);
            System.out.println("Updated Service Order: " + upSO);
            ServiceOrderDto SOd = convertToDto(upSO);
            return ResponseEntity.status(HttpStatus.OK).body(SOd);
        } catch (RuntimeException e) {
            System.out.println("Service Order not found for Id: " + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
    public Long getCountOfAllServiceOrders() {
        return serviceOrderDao.countAllServiceOrders();
    }


    @Transactional
    public ResponseEntity<ServiceOrderDto> softDeleteServiceOrder(Long id) {
        try {
            ServiceOrder SO = serviceOrderDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(RuntimeException::new);
            SO.setDeletedAt(LocalDateTime.now());
            ServiceOrder deletedSO = serviceOrderDao.save(SO);
            ServiceOrderDto SOd = convertToDto(deletedSO);

            List<ServiceOrderDetail> lSOD = serviceOrderDetailService.getAllSODsBySOId(id);
            lSOD.forEach(sod -> serviceOrderDetailService.softDeleteServiceOrderDetail(sod.getId()));

            List<APSOTransaction> apsoTransactions=apsoTransactionService.getAllAPSOTsBySOId(id);
            apsoTransactions.forEach(apsoTransaction -> apsoTransactionService.softDeleteAPSOTransaction(apsoTransaction.getId()));

            System.out.println("Deleted ServiceOrder: " + deletedSO);
            return ResponseEntity.status(HttpStatus.OK).body(SOd);
        } catch (RuntimeException e) {
            System.out.println("Service Order not found for Id: " + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    private ServiceOrderDto convertToDto(ServiceOrder serviceOrder) {
        ServiceOrderDto dto = new ServiceOrderDto();
        dto.setId(serviceOrder.getId());
        dto.setItemCode(serviceOrder.getItem().getCode());
        dto.setVendorId(serviceOrder.getVendor().getId());
        dto.setServiceOrderTypeId(serviceOrder.getServiceOrderType().getId());
        dto.setVendorName(serviceOrder.getVendor().getName());
        dto.setServiceOrderTypeName(serviceOrder.getServiceOrderType().getName());
        dto.setOrderDate(serviceOrder.getOrderDate());
        dto.setRate(serviceOrder.getRate());
        dto.setDescription(serviceOrder.getDescription());
        dto.setStatus(serviceOrder.getStatus());
        dto.setValidFrom(serviceOrder.getValidFrom());
        dto.setValidTill(serviceOrder.getValidTill());
        dto.setCreatedAt(serviceOrder.getCreatedAt());
        dto.setUpdatedAt(serviceOrder.getUpdatedAt());
        dto.setCreatedBy(serviceOrder.getCreatedBy());
        dto.setModifiedBy(serviceOrder.getModifiedBy());
        dto.setDeletedAt(serviceOrder.getDeletedAt());
        dto.setVersion(serviceOrder.getVersion());
        return dto;
    }

    public List<ServiceOrder> getServiceOrdersByVendorId(Long id) {
        return serviceOrderDao.findByVendorIdAndDeletedAtIsNull(id);
    }

    public List<ServiceOrder> getServiceOrdersByServiceOrderTypeId(Long id) {
        return serviceOrderDao.findByServiceOrderTypeIdAndDeletedAtIsNull(id);
    }

    public List<ServiceOrder> getServiceOrdersByItemCode(String code) {
        return serviceOrderDao.findByItemCodeAndDeletedAtIsNull(code);
    }

}
