package com.ahgg.erp.fin.service;

import com.ahgg.erp.fin.dao.ARTransactionDao;
import com.ahgg.erp.fin.dao.ARAccountDao;
import com.ahgg.erp.fin.dto.ARTransactionDto;
import com.ahgg.erp.fin.dto.GeneralLedgerDto;
import com.ahgg.erp.fin.model.ARTransaction;
import com.ahgg.erp.fin.model.ARAccount;
import com.ahgg.erp.fin.dao.OrderDao;
import com.ahgg.erp.fin.model.Order;
import jakarta.transaction.Transactional;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ARTransactionService {

    @Autowired
    private ARTransactionDao arTransactionDao;

    @Autowired
    private ARAccountDao arAccountDao;

    @Autowired
    private OrderDao orderDao;

    @Autowired
    private GeneralLedgerService generalLedgerService;

    public ResponseEntity<ARTransactionDto> createARTransaction(ARTransactionDto dto) {
        ARTransaction arTransaction = new ARTransaction();
        try {
            Order order = orderDao.findByIdAndDeletedAtIsNull(dto.getOrderId()).orElseThrow(RuntimeException::new);
            arTransaction.setOrder(order);
        } catch (RuntimeException e) {
            System.out.println("Order not found for id: " + dto.getOrderId());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        try {
            ARAccount arAccount = arAccountDao.findByIdAndDeletedAtIsNull(dto.getArAccountId())
                    .orElseThrow(RuntimeException::new);
            arTransaction.setArAccount(arAccount);
        } catch (RuntimeException e) {
            System.out.println("Account Receivable not found for id: " + dto.getOrderId());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        BeanUtils.copyProperties(dto, arTransaction, "id", "arAccount", "order");

        GeneralLedgerDto dto1 = new GeneralLedgerDto();
        BeanUtils.copyProperties(arTransaction, dto1);
        dto1.setOrder(arTransaction.getOrder().getItem());
        dto1.setFromAccount(arTransaction.getArAccount().getAccountNumber());
        generalLedgerService.createGeneralLedger(dto1);

        ARTransaction createdTransaction = arTransactionDao.save(arTransaction);
        System.out.println("Created Transaction : " + createdTransaction);
        return ResponseEntity.status(HttpStatus.CREATED).body(convertToDto(createdTransaction));
    }


    public ResponseEntity<List<ARTransactionDto>> getAllARTransactions() {
        List<ARTransactionDto> transactions = arTransactionDao.findByDeletedAtIsNull().stream()
                .map(this::convertToDto)
                .toList();
        System.out.println("AR Transactions :" + transactions);
        return ResponseEntity.status(HttpStatus.OK).body(transactions);
    }

    public ResponseEntity<ARTransactionDto> getARTransactionById(Long id) {
        try {
            ARTransaction transaction = arTransactionDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(RuntimeException::new);
            System.out.println("Transactions : " + transaction);
            return ResponseEntity.status(HttpStatus.OK).body(convertToDto(transaction));
        } catch (RuntimeException e) {
            System.out.println("Transaction Not found for Id : " + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    public ResponseEntity<ARTransactionDto> updateARTransaction(Long id, ARTransactionDto dto) {
        try {
            ARTransaction transaction = arTransactionDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(RuntimeException::new);
            BeanUtils.copyProperties(dto, transaction, "id", "createdBy", "createdAt", "arAccount", "order");
            ARTransaction updatedTransaction = arTransactionDao.save(transaction);
            return ResponseEntity.status(HttpStatus.OK).body(convertToDto(updatedTransaction));
        } catch (RuntimeException e) {
            System.out.println("Transaction Not found for Id : " + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    @Transactional
    public ResponseEntity<ARTransactionDto> softDeleteARTransaction(Long id) {
        try {
            ARTransaction transaction = arTransactionDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(RuntimeException::new);
            transaction.setDeletedAt(LocalDateTime.now());
            ARTransaction deletedTransaction = arTransactionDao.save(transaction);
            System.out.println("Soft Deleted Transaction : " + deletedTransaction);
            return ResponseEntity.status(HttpStatus.OK).body(convertToDto(deletedTransaction));
        } catch (RuntimeException e) {
            System.out.println("Transaction Not found for Id : " + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    private ARTransactionDto convertToDto(ARTransaction transaction) {
        ARTransactionDto dto = new ARTransactionDto();
        dto.setId(transaction.getId());
        dto.setArAccountId(transaction.getArAccount().getId());
        dto.setFromAccount(transaction.getArAccount().getAccountNumber());
        dto.setOrderId(transaction.getOrder().getId());
        dto.setToAccount(transaction.getToAccount());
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
        return ResponseEntity.status(HttpStatus.OK).body(arTransactionDao.countByDeletedAtIsNull());
    }
}
