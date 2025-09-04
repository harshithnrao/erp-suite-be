package com.ahgg.erp.fin.service;


import com.ahgg.erp.crm.dao.CustomerDao;
import com.ahgg.erp.crm.model.Customer;
import com.ahgg.erp.fin.dao.ARAccountDao;
import com.ahgg.erp.fin.dto.ARAccountDto;
import com.ahgg.erp.fin.model.ARAccount;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ARAccountService {

    @Autowired
    private ARAccountDao ARAccountDao;

    @Autowired
    private CustomerDao customerDao;

    public ResponseEntity<ARAccountDto> createAccountReceivable(ARAccountDto dto) {
        ARAccount ARAccount = new ARAccount();
        try {
            Customer customer = customerDao.findByIdAndDeletedAtIsNull(dto.getCustomerId())
                    .orElseThrow(RuntimeException::new);
            ARAccount.setCustomer(customer);
        } catch (RuntimeException e) {
            System.out.println("Customer not found for id: " + dto.getCustomerId());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        BeanUtils.copyProperties(dto, ARAccount, "id", "customer");
        ARAccount savedARAccount = ARAccountDao.save(ARAccount);
        System.out.println("Created AccountReceivable: " + savedARAccount);
        return ResponseEntity.status(HttpStatus.CREATED).body(convertToDto(savedARAccount));
    }

    public ResponseEntity<ARAccountDto> readAccountReceivable(Long id) {
        try {
            ARAccount ARAccount = ARAccountDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(() -> new RuntimeException("AccountReceivable not found"));
            ARAccountDto dto = convertToDto(ARAccount);
            return ResponseEntity.status(HttpStatus.OK).body(dto);
        } catch (RuntimeException e) {
            System.out.println("AccountReceivable not found for id :" + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    public ResponseEntity<List<ARAccountDto>> readAllAccountsPayable() {
        List<ARAccountDto> accountReceivable = ARAccountDao.findByDeletedAtIsNull().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
        System.out.println("List of AccountPayable: " + accountReceivable);
        return ResponseEntity.status(HttpStatus.OK).body(accountReceivable);
    }

    public ResponseEntity<ARAccountDto> updateAccountReceivable(Long id, ARAccountDto dto) {
        ARAccount ARAccount = null;
        try {
            ARAccount = ARAccountDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(() -> new RuntimeException("AccountReceivable not found"));
        } catch (RuntimeException e) {
            System.out.println("AccountReceivable not found for id :" + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        BeanUtils.copyProperties(dto, ARAccount, "id", "createdAt", "createdBy", "customer");
        ARAccount updatedARAccount = ARAccountDao.save(ARAccount);
        return ResponseEntity.status(HttpStatus.OK).body(convertToDto(updatedARAccount));
    }

    public ResponseEntity<ARAccountDto> softDeleteAccountReceivable(Long id) {
        try {
            ARAccount ARAccount = ARAccountDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(() -> new RuntimeException("AccountReceivable not found"));
            ARAccount.setDeletedAt(LocalDateTime.now());
            ARAccount softDeletedAR = ARAccountDao.save(ARAccount);
            System.out.println("Soft Deleted Account Receivable : " + softDeletedAR);
            return ResponseEntity.status(HttpStatus.OK).body(convertToDto(softDeletedAR));
        } catch (RuntimeException e) {
            System.out.println("AccountReceivable not found for id :"+id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    private ARAccountDto convertToDto(ARAccount ARAccount) {
        ARAccountDto dto = new ARAccountDto();
        BeanUtils.copyProperties(ARAccount, dto);
        dto.setCustomerId(ARAccount.getCustomer().getId());
        dto.setCustomerName(ARAccount.getCustomer().getName());
        return dto;
    }

    public ResponseEntity<Long> countByDeletedAtIsNull() {
        Long count = ARAccountDao.countByDeletedAtIsNull();
        System.out.println("Number of entries :" + count);
        return ResponseEntity.status(HttpStatus.OK).body(count);
    }


    public List<ARAccount> getArsByCustomerId(Long id) {
        return ARAccountDao.findByCustomerIdAndDeletedAtIsNull(id);
    }
}
