package com.ahgg.erp.fin.service;

import com.ahgg.erp.fin.dao.APAccountDao;
import com.ahgg.erp.fin.dao.APPOTransactionDao;
import com.ahgg.erp.fin.dto.APPOTransactionDto;
import com.ahgg.erp.fin.dto.GeneralLedgerDto;
import com.ahgg.erp.fin.model.APAccount;
import com.ahgg.erp.fin.model.APPOTransaction;
import com.ahgg.erp.scm.dao.PurchaseOrderDao;
import com.ahgg.erp.scm.model.PurchaseOrder;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class APPOTransactionService {

    @Autowired
    APPOTransactionDao apPOTransactionDao;

    @Autowired
    PurchaseOrderDao purchaseOrderDao;

    @Autowired
    APAccountDao apAccountDao;

    @Autowired
    GeneralLedgerService generalLedgerService;

    public ResponseEntity<APPOTransactionDto> createAPPOTransaction(APPOTransactionDto dto) {
        APPOTransaction apPOTransaction = new APPOTransaction();
        try {
            PurchaseOrder purchaseOrder = purchaseOrderDao.findByIdAndDeletedAtIsNull(dto.getPurchaseOrderId())
                    .orElseThrow(RuntimeException::new);
            apPOTransaction.setPurchaseOrder(purchaseOrder);
        } catch (RuntimeException e) {
            System.out.println("PurchaseOrder Not Found For Id : " + dto.getPurchaseOrderId());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        try {
            APAccount apAccount = apAccountDao.findByIdAndDeletedAtIsNull(dto.getApAccountId())
                    .orElseThrow(RuntimeException::new);
            apPOTransaction.setApAccount(apAccount);
        } catch (RuntimeException e) {
            System.out.println("AP Account Not Found For Id : " + dto.getApAccountId());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        BeanUtils.copyProperties(dto, apPOTransaction, "id", "purchaseOrder", "apAccount");

        GeneralLedgerDto dto1=new GeneralLedgerDto();
        BeanUtils.copyProperties(apPOTransaction,dto1);
        dto1.setOrder(apPOTransaction.getPurchaseOrder().getItemCode().getName());
        dto1.setToAccount(apPOTransaction.getApAccount().getAccountNumber());
        generalLedgerService.createGeneralLedger(dto1);

        APPOTransaction createdAPPOTransaction = apPOTransactionDao.save(apPOTransaction);
        System.out.println("Created APPO Transaction : " + createdAPPOTransaction);
        return ResponseEntity.status(HttpStatus.CREATED).body(convertToDto(createdAPPOTransaction));
    }


    public ResponseEntity<List<APPOTransactionDto>> getAllAPPOTransactions() {
        List<APPOTransactionDto> apPOTransactions = apPOTransactionDao.findByDeletedAtIsNull().stream()
                .map(this::convertToDto)
                .toList();
        System.out.println("APPO Transactions: " + apPOTransactions);
        return ResponseEntity.status(HttpStatus.OK).body(apPOTransactions);
    }

    public ResponseEntity<APPOTransactionDto> getAPPOTransactionById(Long id) {
        try {
            APPOTransaction apPOTransaction = apPOTransactionDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(RuntimeException::new);
            System.out.println("APPO Transaction : " + apPOTransaction);
            return ResponseEntity.status(HttpStatus.OK).body(convertToDto(apPOTransaction));
        } catch (RuntimeException e) {
            System.out.println("APPO Transaction Not Found : " + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    public ResponseEntity<APPOTransactionDto> updateAPPOTransaction(Long id, APPOTransactionDto apPOTransactionDto) {
        try {
            APPOTransaction apPOTransaction = apPOTransactionDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(RuntimeException::new);
            BeanUtils.copyProperties(apPOTransactionDto, apPOTransaction, "id", "createdBy", "createdAt", "purchaseOrder", "apAccount");
            APPOTransactionDto updatedAPPOTransaction = convertToDto(apPOTransactionDao.save(apPOTransaction));
            System.out.println("Updated APPO Transaction : " + updatedAPPOTransaction);
            return ResponseEntity.status(HttpStatus.OK).body(updatedAPPOTransaction);
        } catch (RuntimeException e) {
            System.out.println("APPO Transaction Not Found : " + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    @Transactional
    public ResponseEntity<APPOTransactionDto> softDeleteAPPOTransaction(Long id) {
        try {
            APPOTransaction apPOTransaction = apPOTransactionDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(RuntimeException::new);
            apPOTransaction.setDeletedAt(LocalDateTime.now());
            APPOTransaction deletedAPPOTransaction = apPOTransactionDao.save(apPOTransaction);
            System.out.println("Deleted APPO Transaction: " + deletedAPPOTransaction);
            return ResponseEntity.status(HttpStatus.OK).body(convertToDto(deletedAPPOTransaction));
        } catch (RuntimeException e) {
            System.out.println("APPO Transaction Not Found : " + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    private APPOTransactionDto convertToDto(APPOTransaction apPOTransaction) {
        APPOTransactionDto dto = new APPOTransactionDto();
        dto.setId(apPOTransaction.getId());
        dto.setPurchaseOrderId(apPOTransaction.getPurchaseOrder().getId());
        dto.setApAccountId(apPOTransaction.getApAccount().getId());
        dto.setToAccount(apPOTransaction.getApAccount().getAccountNumber());
        dto.setFromAccount(apPOTransaction.getFromAccount());
        dto.setTransactionDate(apPOTransaction.getTransactionDate());
        dto.setTotalAmount(apPOTransaction.getTotalAmount());
        dto.setPendingAmount(apPOTransaction.getPendingAmount());
        dto.setDescription(apPOTransaction.getDescription());
        dto.setTransactionType(apPOTransaction.getTransactionType());
        dto.setFormat(apPOTransaction.getFormat());
        dto.setValidFrom(apPOTransaction.getValidFrom());
        dto.setValidTill(apPOTransaction.getValidTill());
        dto.setCreatedAt(apPOTransaction.getCreatedAt());
        dto.setUpdatedAt(apPOTransaction.getUpdatedAt());
        dto.setCreatedBy(apPOTransaction.getCreatedBy());
        dto.setModifiedBy(apPOTransaction.getModifiedBy());
        dto.setDeletedAt(apPOTransaction.getDeletedAt());
        dto.setVersion(apPOTransaction.getVersion());
        return dto;
    }

    public ResponseEntity<Long> count() {
        return ResponseEntity.status(HttpStatus.OK).body(apAccountDao.countByDeletedAtIsNull());
    }

    public List<APPOTransaction> getAllAPPOTsByAPAsId(Long id) {
        return apPOTransactionDao.findByAPAccountIdAndDeletedAtIsNull(id);
    }

    public List<APPOTransaction> getAllAPPOTsByPOId(Long id) {
        return apPOTransactionDao.findByPOIdAndDeletedAtIsNull(id);
    }
}
