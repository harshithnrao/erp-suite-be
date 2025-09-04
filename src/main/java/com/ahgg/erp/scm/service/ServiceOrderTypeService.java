package com.ahgg.erp.scm.service;

import com.ahgg.erp.scm.dao.ServiceOrderTypeDao;
import com.ahgg.erp.scm.model.ServiceOrder;
import com.ahgg.erp.scm.model.ServiceOrderType;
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
public class ServiceOrderTypeService {

    @Autowired
    ServiceOrderTypeDao serviceOrderTypeDao;

    @Autowired
    ServiceOrderService serviceOrderService;

    public ResponseEntity<ServiceOrderType> createServiceOrderType(ServiceOrderType serviceOrderType) {
        ServiceOrderType createdServiceOrderType = serviceOrderTypeDao.save(serviceOrderType);
        System.out.println("CreatedServiceOrderType: " + createdServiceOrderType);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdServiceOrderType);
    }

    public ResponseEntity<ServiceOrderType> getServiceOrderType(Long id) {
        try {
            ServiceOrderType serviceOrderType = serviceOrderTypeDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(RuntimeException::new);
            System.out.println("serviceOrderType: " + serviceOrderType);
            return ResponseEntity.status(HttpStatus.OK).body(serviceOrderType);
        } catch (RuntimeException e) {
            System.out.println("Service Order Type not found for id: " + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    public ResponseEntity<List<ServiceOrderType>> getAllServiceOrderTypes() {
        List<ServiceOrderType> serviceOrderTypes = serviceOrderTypeDao.findByDeletedAtIsNull();
        System.out.println("ServiceOrderTypes: " + serviceOrderTypes);
        return ResponseEntity.status(HttpStatus.OK).body(serviceOrderTypes);
    }

    public ResponseEntity<ServiceOrderType> updateServiceOrderType(Long id, ServiceOrderType serviceOrderType) {
        try {
            ServiceOrderType existing = serviceOrderTypeDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(RuntimeException::new);
            BeanUtils.copyProperties(serviceOrderType, existing, "id", "createdAt", "createdBy");
            ServiceOrderType updatedServiceOrderType = serviceOrderTypeDao.save(existing);
            System.out.println("UpdatedServiceOrderType: " + updatedServiceOrderType);
            return ResponseEntity.status(HttpStatus.OK).body(updatedServiceOrderType);
        } catch (RuntimeException e) {
            System.out.println("Service Order Type not found for id: " + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
    @Transactional
    public ResponseEntity<ServiceOrderType> softDeleteServiceOrderType(Long id) {
        try {
            ServiceOrderType serviceOrderType = serviceOrderTypeDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(RuntimeException::new);
            serviceOrderType.setDeletedAt(LocalDateTime.now());
            ServiceOrderType deletedServiceOrderType = serviceOrderTypeDao.save(serviceOrderType);

            List<ServiceOrder> serviceOrders=serviceOrderService.getServiceOrdersByServiceOrderTypeId(serviceOrderType.getId());
            serviceOrders.forEach(so->serviceOrderService.softDeleteServiceOrder(so.getId()));

            System.out.println("deletedServiceOrderType: " + deletedServiceOrderType);
            return ResponseEntity.ok(serviceOrderType);
        } catch (RuntimeException e) {
            System.out.println("Service Order Type not found for id: " + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

}

