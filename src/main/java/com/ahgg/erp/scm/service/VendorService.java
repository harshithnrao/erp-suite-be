package com.ahgg.erp.scm.service;

import com.ahgg.erp.fin.model.APAccount;
import com.ahgg.erp.fin.service.APAccountService;
import com.ahgg.erp.scm.dao.VendorDao;
import com.ahgg.erp.scm.model.Logistic;
import com.ahgg.erp.scm.model.PurchaseOrder;
import com.ahgg.erp.scm.model.ServiceOrder;
import com.ahgg.erp.scm.model.Vendor;
import jakarta.transaction.Transactional;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class VendorService {

    @Autowired
    VendorDao vendorDao;

    @Autowired
    PurchaseOrderService purchaseOrderService;

    @Autowired
    ServiceOrderService serviceOrderService;

    @Autowired
    LogisticService logisticService;

    @Autowired
    APAccountService APAccountService;

    public ResponseEntity<Vendor> createVendor(Vendor vendor) {
        Vendor createdVendor = vendorDao.save(vendor);
        System.out.println("createdVendor: " + createdVendor);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdVendor);
    }

    public ResponseEntity<List<Vendor>> readAllVendors() {
        List<Vendor> vendorList = vendorDao.findByDeletedAtIsNull();
        System.out.println("listOfVendor: " + vendorList);
        return ResponseEntity.status(HttpStatus.OK).body(vendorList);
    }

    public ResponseEntity<Vendor> readVendor(Long id) {
        try {
            Vendor vendor = vendorDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(RuntimeException::new);
            System.out.println("vendor: " + vendor);
            return ResponseEntity.status(HttpStatus.OK).body(vendor);
        } catch (RuntimeException e) {
            System.out.println("Vendor not found");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    public ResponseEntity<Vendor> updateVendor(Long id, Vendor vendor) {
        try {
            Vendor exVendor = vendorDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(RuntimeException::new);
            BeanUtils.copyProperties(vendor, exVendor, "id", "createdAt", "createdBy");
            Vendor updatedVendor = vendorDao.save(exVendor);
            System.out.println("updatedVendor: " + updatedVendor);
            return ResponseEntity.status(HttpStatus.OK).body(updatedVendor);
        } catch (RuntimeException e) {
            System.out.println("Vendor not found");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
    @Transactional
    public ResponseEntity<Vendor> softDeleteVendor(Long id) {
        try {
            Vendor vendor = vendorDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(() -> new RuntimeException("Vendor Not Found"));
            vendor.setDeletedAt(LocalDateTime.now());
            vendorDao.save(vendor);
            System.out.println("deletedVendor: " + vendor);

            List<PurchaseOrder> purchaseOrdersByVendorId=purchaseOrderService.getPurchaseOrdersByVendorId(vendor.getId());
            purchaseOrdersByVendorId.forEach(po->purchaseOrderService.softDeletePurchaseOrder(po.getId()));

            List<ServiceOrder> serviceOrders=serviceOrderService.getServiceOrdersByVendorId(vendor.getId());
            serviceOrders.forEach(so->serviceOrderService.softDeleteServiceOrder(so.getId()));

            List<Logistic> logistics=logisticService.getLogisticsByVendorId(vendor.getId());
            logistics.forEach(logistic -> logisticService.softDeleteLogistic(logistic.getId()));

            List<APAccount> APAccounts = APAccountService.getAPsByVendorId(id);
            APAccounts.forEach(accountPayable -> APAccountService.softDeleteAccountPayable(accountPayable.getId()));

            return ResponseEntity.status(HttpStatus.OK).body(vendor);
        } catch (RuntimeException e) {
            System.out.println("Vendor Not Found");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
    public Long getCountOfAllVendors() {
        return vendorDao.countAllVendors();
    }

}
