package com.ahgg.erp.fin.service;

import com.ahgg.erp.fin.dao.APSOTransactionDao;
import com.ahgg.erp.fin.dao.APAccountDao;
import com.ahgg.erp.fin.dto.APSOTransactionDto;
import com.ahgg.erp.fin.dto.GeneralLedgerDto;
import com.ahgg.erp.fin.model.APPOTransaction;
import com.ahgg.erp.fin.model.APSOTransaction;
import com.ahgg.erp.fin.model.APAccount;
import com.ahgg.erp.scm.dao.ServiceOrderDao;
import com.ahgg.erp.scm.model.PurchaseOrder;
import com.ahgg.erp.scm.model.ServiceOrder;
import jakarta.transaction.Transactional;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class APSOTransactionService {

    @Autowired
    private APSOTransactionDao apsoTransactionDao;

    @Autowired
    private APAccountDao apAccountDao;

    @Autowired
    private ServiceOrderDao serviceOrderDao;

    @Autowired
    private GeneralLedgerService generalLedgerService;


    public ResponseEntity<APSOTransactionDto> createAPSOTransaction(APSOTransactionDto dto) {
        APSOTransaction apsoTransaction = new APSOTransaction();
        try {
            ServiceOrder serviceOrderOrder = serviceOrderDao.findByIdAndDeletedAtIsNull(dto.getServiceOrderId())
                    .orElseThrow(RuntimeException::new);
            apsoTransaction.setServiceOrder(serviceOrderOrder);
        } catch (RuntimeException e) {
            System.out.println("Service Order Not Found For Id : " + dto.getServiceOrderId());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        try {
            APAccount apAccount = apAccountDao.findByIdAndDeletedAtIsNull(dto.getApAccountId())
                    .orElseThrow(RuntimeException::new);
            apsoTransaction.setApAccount(apAccount);
        } catch (RuntimeException e) {
            System.out.println("AP Account Not Found For Id : " + dto.getApAccountId());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        BeanUtils.copyProperties(dto, apsoTransaction, "id", "apAccount", "serviceOrder");

        GeneralLedgerDto dto1 = new GeneralLedgerDto();
        BeanUtils.copyProperties(apsoTransaction, dto1);
        dto1.setOrder(apsoTransaction.getServiceOrder().getItem().getName());
        dto1.setToAccount(apsoTransaction.getApAccount().getAccountNumber());
        generalLedgerService.createGeneralLedger(dto1);

        APSOTransaction createdTransaction = apsoTransactionDao.save(apsoTransaction);
        System.out.println("Created  SO Transaction : " + createdTransaction);
        return ResponseEntity.status(HttpStatus.CREATED).body(convertToDto(createdTransaction));
    }


    public ResponseEntity<List<APSOTransactionDto>> getAllAPSOTransactions() {
        List<APSOTransactionDto> transactions = apsoTransactionDao.findByDeletedAtIsNull().stream()
                .map(this::convertToDto)
                .toList();
        return ResponseEntity.status(HttpStatus.OK).body(transactions);
    }

    public ResponseEntity<APSOTransactionDto> getAPSOTransactionById(Long id) {
        try {
            APSOTransaction transaction = apsoTransactionDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(RuntimeException::new);
            return ResponseEntity.status(HttpStatus.OK).body(convertToDto(transaction));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    public ResponseEntity<APSOTransactionDto> updateAPSOTransaction(Long id, APSOTransactionDto dto) {
        try {
            APSOTransaction transaction = apsoTransactionDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(RuntimeException::new);
            BeanUtils.copyProperties(dto, transaction, "id", "createdBy", "createdAt", "apAccount", "serviceOrder");
            APSOTransaction updatedTransaction = apsoTransactionDao.save(transaction);
            return ResponseEntity.status(HttpStatus.OK).body(convertToDto(updatedTransaction));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    @Transactional
    public ResponseEntity<APSOTransactionDto> softDeleteAPSOTransaction(Long id) {
        try {
            APSOTransaction transaction = apsoTransactionDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(RuntimeException::new);
            transaction.setDeletedAt(LocalDateTime.now());
            APSOTransaction deletedTransaction = apsoTransactionDao.save(transaction);
            return ResponseEntity.status(HttpStatus.OK).body(convertToDto(deletedTransaction));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    private APSOTransactionDto convertToDto(APSOTransaction transaction) {
        APSOTransactionDto dto = new APSOTransactionDto();
        dto.setId(transaction.getId());
        dto.setApAccountId(transaction.getApAccount().getId());
        dto.setToAccount(transaction.getApAccount().getAccountNumber());
        dto.setServiceOrderId(transaction.getServiceOrder().getId());
        dto.setFromAccount(transaction.getFromAccount());
        dto.setTransactionDate(transaction.getTransactionDate());
        dto.setTotalAmount(transaction.getTotalAmount());
        dto.setPendingAmount(transaction.getPendingAmount());
        dto.setDescription(transaction.getDescription());
        dto.setTransactionType(transaction.getTransactionType());
        dto.setFormat(transaction.getFormat());
        dto.setValidFrom(transaction.getValidFrom());
        dto.setValidTill(transaction.getValidTill());
        dto.setCreatedAt(transaction.getCreatedAt());
        dto.setUpdatedAt(transaction.getUpdatedAt());
        dto.setCreatedBy(transaction.getCreatedBy());
        dto.setModifiedBy(transaction.getModifiedBy());
        dto.setDeletedAt(transaction.getDeletedAt());
        dto.setVersion(transaction.getVersion());
        return dto;
    }

    public ResponseEntity<Long> count() {
        return ResponseEntity.status(HttpStatus.OK).body(apsoTransactionDao.countByDeletedAtIsNull());
    }

    public List<APSOTransaction> getAllAPSOTsByAPAsId(Long id) {
        return apsoTransactionDao.findByAPAccountIdAndDeletedAtIsNull(id);
    }

    public List<APSOTransaction> getAllAPSOTsBySOId(Long id) {
        return apsoTransactionDao.findBySOIdAndDeletedAtIsNull(id);
    }
}
