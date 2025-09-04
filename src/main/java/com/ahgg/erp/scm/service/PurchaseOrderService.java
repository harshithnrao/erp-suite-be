package com.ahgg.erp.scm.service;

import com.ahgg.erp.fin.model.APPOTransaction;
import com.ahgg.erp.fin.service.APPOTransactionService;
import com.ahgg.erp.scm.dao.ItemDao;
import com.ahgg.erp.scm.dao.PurchaseOrderDao;
import com.ahgg.erp.scm.dao.VendorDao;
import com.ahgg.erp.scm.dto.PurchaseOrderDto;
import com.ahgg.erp.scm.model.Item;
import com.ahgg.erp.scm.model.PurchaseOrder;
import com.ahgg.erp.scm.model.Vendor;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.beans.BeanUtils;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class PurchaseOrderService {

    @Autowired
    private PurchaseOrderDao purchaseOrderDao;

    @Autowired
    private ItemDao itemDao;

    @Autowired
    private VendorDao vendorDao;

    @Autowired
    private APPOTransactionService appoTransactionService;

    public ResponseEntity<PurchaseOrderDto> createPurchaseOrder(PurchaseOrderDto purchaseOrderDto) {
        PurchaseOrder purchaseOrder = new PurchaseOrder();
        try {
            Item item = itemDao.findByCodeAndDeletedAtIsNull(purchaseOrderDto.getItemCode())
                    .orElseThrow(RuntimeException::new);
            purchaseOrder.setItemCode(item);
        } catch (Exception e) {
            System.out.println("Item not found or softDeleted: " + purchaseOrderDto.getItemCode());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        try {
            Vendor vendor = vendorDao.findByIdAndDeletedAtIsNull(purchaseOrderDto.getVendorId())
                    .orElseThrow(RuntimeException::new);
            purchaseOrder.setVendor(vendor);
        } catch (RuntimeException e) {
            System.out.println("Vendor not found or soft deleted: " + purchaseOrderDto.getVendorId());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        BeanUtils.copyProperties(purchaseOrderDto, purchaseOrder, "id", "vendor", "itemCode");
        purchaseOrderDao.save(purchaseOrder);
        PurchaseOrderDto pod = convertToDto(purchaseOrder);
        System.out.println("Created Purchase Order: " + purchaseOrder);
        return ResponseEntity.status(HttpStatus.CREATED).body(pod);
    }

    public ResponseEntity<PurchaseOrderDto> readPurchaseOrder(Long id) {
        try {
            PurchaseOrder po = purchaseOrderDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(() -> new RuntimeException("PO not found"));
            PurchaseOrderDto pod = convertToDto(po);
            return ResponseEntity.ok(pod);
        } catch (RuntimeException e) {
            System.out.println("PO not found or it is not active for id: " + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    public ResponseEntity<List<PurchaseOrderDto>> readAllPurchaseOrders() {
        List<PurchaseOrder> po = purchaseOrderDao.findByDeletedAtIsNull();
        List<PurchaseOrderDto> pod = getActivePurchaseOrders(po);
        System.out.println(pod);
        return ResponseEntity.ok(pod);
    }

    public ResponseEntity<PurchaseOrderDto> updatePurchaseOrder(Long id, PurchaseOrderDto purchaseOrderDto) {
        try {
            PurchaseOrder exPo=purchaseOrderDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(RuntimeException::new);
            BeanUtils.copyProperties(purchaseOrderDto,exPo,"id", "createdAt", "createdBy");
            PurchaseOrder updatedPo=purchaseOrderDao.save(exPo);
            System.out.println("Updated Purchase Order: "+updatedPo);
            PurchaseOrderDto pod=convertToDto(updatedPo);
            return ResponseEntity.status(HttpStatus.OK).body(pod);
        } catch (RuntimeException e) {
            System.out.println("Purchase Order Not found");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
    @Transactional
    public ResponseEntity<PurchaseOrderDto> softDeletePurchaseOrder(Long id) {
        try {
            PurchaseOrder purchaseOrder = purchaseOrderDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(RuntimeException::new);
            purchaseOrder.setDeletedAt(LocalDateTime.now());
            purchaseOrderDao.save(purchaseOrder);
            System.out.println("Deleted purchase order: "+purchaseOrder);

            List<APPOTransaction> appoTransactions=appoTransactionService.getAllAPPOTsByPOId(id);
            appoTransactions.forEach(appoTransaction -> appoTransactionService.softDeleteAPPOTransaction(appoTransaction.getId()));

            PurchaseOrderDto pod=convertToDto(purchaseOrder);
            return ResponseEntity.status(HttpStatus.OK).body(pod);
        } catch (RuntimeException e) {
            System.out.println("Purchase Order Not Found for ID :"+id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
    public List<PurchaseOrderDto> getActivePurchaseOrders(List<PurchaseOrder> po) {
        return po.stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }




//    public ResponseEntity<Void> deletePurchaseOrder(Long id) {
//        return purchaseOrderDao.findById(id)
//                .map(existingOrder -> {
//                    purchaseOrderDao.delete(existingOrder);
//                    return ResponseEntity.noContent().build();
//                })
//                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND));
//    }

    public PurchaseOrderDto convertToDto(PurchaseOrder purchaseOrder) {
        PurchaseOrderDto purchaseOrderDto = new PurchaseOrderDto();

        purchaseOrderDto.setItemCode(purchaseOrder.getItemCode().getCode());
        purchaseOrderDto.setItemCount(purchaseOrder.getItemCount());
        purchaseOrderDto.setVendorId(purchaseOrder.getVendor().getId());
        purchaseOrderDto.setVendorName(purchaseOrder.getVendor().getName());
        purchaseOrderDto.setOrderDate(purchaseOrder.getOrderDate());
        purchaseOrderDto.setRate(purchaseOrder.getRate());
        purchaseOrderDto.setDescription(purchaseOrder.getDescription());
        purchaseOrderDto.setStatus(purchaseOrder.getStatus());
        purchaseOrderDto.setValidFrom(purchaseOrder.getValidFrom());
        purchaseOrderDto.setValidTill(purchaseOrder.getValidTill());
        purchaseOrderDto.setCreatedBy(purchaseOrder.getCreatedBy());
        purchaseOrderDto.setModifiedBy(purchaseOrder.getModifiedBy());
        purchaseOrderDto.setId(purchaseOrder.getId());
        purchaseOrderDto.setVersion(purchaseOrder.getVersion());
        purchaseOrderDto.setCreatedAt(purchaseOrder.getCreatedAt());
        purchaseOrderDto.setUpdatedAt(purchaseOrder.getUpdatedAt());
        purchaseOrderDto.setDeletedAt(purchaseOrder.getDeletedAt());
        return purchaseOrderDto;
    }

    public List<PurchaseOrder> getPurchaseOrdersByItemCode(String code) {
        return purchaseOrderDao.findByItemCodeAndDeletedAtIsNull(code);
    }
    public List<PurchaseOrder> getPurchaseOrdersByVendorId(Long id) {
        return purchaseOrderDao.findByVendorIdAndDeletedAtIsNull(id);
    }
    public Long getCountOfAllPurchaseOrders() {
        return purchaseOrderDao.countAllPurchaseOrders();
    }

}

