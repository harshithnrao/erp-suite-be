package com.ahgg.erp.scm.service;

import com.ahgg.erp.scm.dao.RateSheetDao;
import com.ahgg.erp.scm.dao.ItemDao;
import com.ahgg.erp.crm.dao.CustomerDao;
import com.ahgg.erp.scm.dao.ZoneDao;
import com.ahgg.erp.scm.dto.RateSheetDto;
import com.ahgg.erp.scm.model.RateSheet;
import com.ahgg.erp.scm.model.Item;
import com.ahgg.erp.crm.model.Customer;
import com.ahgg.erp.scm.model.Zone;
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
public class RateSheetService {

    @Autowired
    private RateSheetDao rateSheetDao;

    @Autowired
    private ItemDao itemDao;

    @Autowired
    private CustomerDao customerDao;

    @Autowired
    private ZoneDao zoneDao;

    public ResponseEntity<RateSheetDto> createRateSheet(RateSheetDto dto) {
        RateSheet rateSheet = new RateSheet();
        try {
            Item item = itemDao.findByCodeAndDeletedAtIsNull(dto.getItemCode())
                    .orElseThrow(RuntimeException::new);
            rateSheet.setItem(item);
        } catch (Exception e) {
            System.out.println("Item not found or soft deleted: " + dto.getItemCode());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        try {
            Zone zone = zoneDao.findByCodeAndDeletedAtIsNull(dto.getZoneCode())
                    .orElseThrow(RuntimeException::new);
            rateSheet.setZone(zone);
        } catch (Exception e) {
            System.out.println("Zone not found or soft deleted: " + dto.getZoneCode());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        try {
            Customer customer = customerDao.findByIdAndDeletedAtIsNull(dto.getCustomerId())
                    .orElseThrow(RuntimeException::new);
            rateSheet.setCustomer(customer);
        } catch (Exception e) {
            System.out.println("Customer not found or soft deleted: " + dto.getCustomerId());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        BeanUtils.copyProperties(dto, rateSheet, "id", "item", "zone", "customer");
        RateSheet createdRateSheet = rateSheetDao.save(rateSheet);
        System.out.println("Created RateSheet: " + createdRateSheet);
        return ResponseEntity.status(HttpStatus.CREATED).body(convertToDto(createdRateSheet));
    }

    public ResponseEntity<List<RateSheetDto>> readAllRateSheets() {
        List<RateSheet> rateSheets = rateSheetDao.findByDeletedAtIsNull();
        List<RateSheetDto> dtos = rateSheets.stream().map(this::convertToDto).collect(Collectors.toList());
        System.out.println("List of RateSheets: " + dtos);
        return ResponseEntity.status(HttpStatus.OK).body(dtos);
    }

    public ResponseEntity<RateSheetDto> readRateSheet(Long id) {
        try {
            RateSheet rateSheet = rateSheetDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(RuntimeException::new);
            System.out.println("Rate Sheet: " + rateSheet);
            return ResponseEntity.status(HttpStatus.OK).body(convertToDto(rateSheet));
        } catch (RuntimeException e) {
            System.out.println("Rate Sheet not found for Id: " + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    public ResponseEntity<RateSheetDto> updateRateSheet(Long id, RateSheetDto dto) {
        try {
            RateSheet rateSheet = rateSheetDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(RuntimeException::new);
            BeanUtils.copyProperties(dto, rateSheet, "id", "createdBy", "createdAt");
            RateSheet updatedRateSheet = rateSheetDao.save(rateSheet);
            System.out.println("Updated Rate Sheet: " + updatedRateSheet);
            return ResponseEntity.status(HttpStatus.OK).body(convertToDto(updatedRateSheet));
        } catch (RuntimeException e) {
            System.out.println("Rate Sheet not found for Id: " + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
    @Transactional
    public ResponseEntity<RateSheetDto> softDeleteRateSheet(Long id) {
        try {
            RateSheet rateSheet = rateSheetDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(RuntimeException::new);
            rateSheet.setDeletedAt(LocalDateTime.now());
            RateSheet deletedRateSheet = rateSheetDao.save(rateSheet);
            System.out.println("Soft Deleted Rate Sheet: " + deletedRateSheet);
            return ResponseEntity.status(HttpStatus.OK).body(convertToDto(deletedRateSheet));
        } catch (RuntimeException e) {
            System.out.println("Rate Sheet not found for Id: " + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    private RateSheetDto convertToDto(RateSheet rateSheet) {
        RateSheetDto dto = new RateSheetDto();
        BeanUtils.copyProperties(rateSheet, dto, "itemCode", "zoneCode", "customerId");
        dto.setItemCode(rateSheet.getItem().getCode());
        dto.setCustomerName(rateSheet.getCustomer().getName());
        dto.setZoneCode(rateSheet.getZone().getCode());
        dto.setCustomerId(rateSheet.getCustomer().getId());
        return dto;
    }


    public List<RateSheet> getRateSheetByCustomerId(Long id) {
        return rateSheetDao.findByCustomerIdAndDeletedAtIsNull(id);
    }

    public List<RateSheet> getRateSheetByItemCode(String code) {
        return rateSheetDao.findByItemCodeAndDeletedAtIsNull(code);
    }

    public List<RateSheet> getRateSheetByZoneCode(String code) {
        return rateSheetDao.findByZoneCodeAndDeletedAtIsNull(code);
    }
}
