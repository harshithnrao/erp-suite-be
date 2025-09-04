package com.ahgg.erp.fin.service;

import com.ahgg.erp.fin.dao.APAccountDao;
import com.ahgg.erp.fin.dto.APAccountDto;
import com.ahgg.erp.fin.model.APAccount;
import com.ahgg.erp.fin.model.APPOTransaction;
import com.ahgg.erp.fin.model.APSOTransaction;
import com.ahgg.erp.scm.dao.VendorDao;
import com.ahgg.erp.scm.model.Vendor;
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
public class APAccountService {

    @Autowired
    private APAccountDao APAccountDao;

    @Autowired
    private VendorDao vendorRepository;

    @Autowired
    private APPOTransactionService appoTransactionService;

    @Autowired
    private APSOTransactionService apsoTransactionService;

    public ResponseEntity<APAccountDto> createAccountPayable(APAccountDto dto) {
        APAccount APAccount = new APAccount();
        try {
            Vendor vendor = vendorRepository.findByIdAndDeletedAtIsNull(dto.getVendorId())
                    .orElseThrow(RuntimeException::new);
            APAccount.setVendor(vendor);
        } catch (RuntimeException e) {
            System.out.println("Vendor not found for id: " + dto.getVendorId());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        BeanUtils.copyProperties(dto, APAccount, "id", "vendor");
        APAccount savedAPAccount = APAccountDao.save(APAccount);
        System.out.println("Created AccountPayable: " + savedAPAccount);
        return ResponseEntity.status(HttpStatus.CREATED).body(convertToDto(savedAPAccount));
    }

    public ResponseEntity<List<APAccountDto>> readAllAccountsPayable() {
        List<APAccountDto> accountsPayable = APAccountDao.findByDeletedAtIsNull().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
        System.out.println("List of AccountPayable: " + accountsPayable);
        return ResponseEntity.status(HttpStatus.OK).body(accountsPayable);
    }

    public ResponseEntity<APAccountDto> readAccountPayable(Long id) {
        try {
            APAccount APAccount = APAccountDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(RuntimeException::new);
            APAccountDto dto = convertToDto(APAccount);
            return ResponseEntity.status(HttpStatus.OK).body(dto);
        } catch (RuntimeException e) {
            System.out.println("AccountPayable not found for id: " + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    public ResponseEntity<APAccountDto> updateAccountPayable(Long id, APAccountDto dto) {
        try {
            APAccount APAccount = APAccountDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(RuntimeException::new);
            BeanUtils.copyProperties(dto, APAccount, "id", "createdAt", "createdBy");
            APAccount updatedAPAccount = APAccountDao.save(APAccount);
            System.out.println("Updated AccountPayable: " + updatedAPAccount);
            return ResponseEntity.status(HttpStatus.OK).body(convertToDto(updatedAPAccount));
        } catch (RuntimeException e) {
            System.out.println("AccountPayable not found for id: " + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    @Transactional
    public ResponseEntity<APAccountDto> softDeleteAccountPayable(Long id) {
        try {
            APAccount APAccount = APAccountDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(RuntimeException::new);
            APAccount.setDeletedAt(LocalDateTime.now());
            APAccount deletedAcc = APAccountDao.save(APAccount);
            System.out.println("Soft deleted AccountPayable: " + deletedAcc);

            List<APPOTransaction> appoTransactions=appoTransactionService.getAllAPPOTsByAPAsId(id);
            appoTransactions.forEach(appoTransaction -> appoTransactionService.softDeleteAPPOTransaction(appoTransaction.getId()));

            List<APSOTransaction> apsoTransactions=apsoTransactionService.getAllAPSOTsByAPAsId(id);
            apsoTransactions.forEach(apsoTransaction -> apsoTransactionService.softDeleteAPSOTransaction(apsoTransaction.getId()));

            return ResponseEntity.status(HttpStatus.OK).body(convertToDto(APAccount));
        } catch (RuntimeException e) {
            System.out.println("AccountPayable not found for id: " + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    public ResponseEntity<Long> countByDeletedAtIsNull() {
        long count = APAccountDao.countByDeletedAtIsNull();
        System.out.println("Count of active AccountPayables: " + count);
        return ResponseEntity.status(HttpStatus.OK).body(count);
    }

    private APAccountDto convertToDto(APAccount APAccount) {
        APAccountDto dto = new APAccountDto();
        dto.setId(APAccount.getId());
        dto.setVendorId(APAccount.getVendor().getId());
        dto.setVendorName(APAccount.getVendor().getName());
        dto.setAccountNumber(APAccount.getAccountNumber());
        dto.setBankName(APAccount.getBankName());
        dto.setAccountType(APAccount.getAccountType());
        dto.setIfscCode(APAccount.getIfscCode());
        dto.setBranch(APAccount.getBranch());
        dto.setValidFrom(APAccount.getValidFrom());
        dto.setValidTill(APAccount.getValidTill());
        dto.setCreatedAt(APAccount.getCreatedAt());
        dto.setUpdatedAt(APAccount.getUpdatedAt());
        dto.setCreatedBy(APAccount.getCreatedBy());
        dto.setModifiedBy(APAccount.getModifiedBy());
        dto.setDeletedAt(APAccount.getDeletedAt());
        dto.setVersion(APAccount.getVersion());
        return dto;
    }

    public List<APAccount> getAPsByVendorId(Long id) {
        return APAccountDao.findByVendorIdAndDeletedAtIsNull(id);
    }
}
