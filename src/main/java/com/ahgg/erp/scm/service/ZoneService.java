package com.ahgg.erp.scm.service;

import com.ahgg.erp.scm.dao.ZoneDao;
import com.ahgg.erp.scm.model.RateSheet;
import com.ahgg.erp.scm.model.Zone;
import jakarta.transaction.Transactional;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ZoneService {

    @Autowired
    ZoneDao zoneDao;

    @Autowired
    RateSheetService rateSheetService;

    public ResponseEntity<Zone> createZone(Zone zone) {
        if (zoneDao.existsByCode(zone.getCode())) {
            System.out.println("Category code already exists: " + zone.getCode());
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }
        Zone savedZone = zoneDao.save(zone);
        System.out.println("createdZone: " + savedZone);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedZone);
    }

    public ResponseEntity<List<Zone>> readAllZones() {
        List<Zone> zoneList = zoneDao.findByDeletedAtIsNull();
        System.out.println("ListOfZones: " + zoneList);
        return ResponseEntity.status(HttpStatus.OK).body(zoneList);
    }

    public ResponseEntity<Zone> readZone(Long id) {
        try {
            Zone zone = zoneDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(RuntimeException::new);
            System.out.println("zone: " + zone);
            return ResponseEntity.status(HttpStatus.OK).body(zone);
        } catch (RuntimeException e) {
            System.out.println("Zone not found");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    public ResponseEntity<Zone> updateZone(Long id, Zone zone) {
        try {
            Zone existingZone = zoneDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(RuntimeException::new);
            BeanUtils.copyProperties(zone, existingZone, "id", "createdAt", "createdBy");
            Zone updatedZone = zoneDao.save(existingZone);
            System.out.println("updatedZone: " + updatedZone);
            return ResponseEntity.status(HttpStatus.OK).body(updatedZone);
        } catch (RuntimeException e) {
            System.out.println("Zone not found");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    @Transactional
    public ResponseEntity<Zone> softDeleteZone(Long id) {
        try {
            Zone zone = zoneDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(RuntimeException::new);
            zone.setDeletedAt(LocalDateTime.now());
            Zone deletedZone = zoneDao.save(zone);
            System.out.println("deletedZone: " + deletedZone);

            List<RateSheet> rateSheets = rateSheetService.getRateSheetByZoneCode(zone.getCode());
            rateSheets.forEach(rateSheet -> rateSheetService.softDeleteRateSheet(rateSheet.getId()));

            return ResponseEntity.status(HttpStatus.OK).body(deletedZone);
        } catch (RuntimeException e) {
            System.out.println("Zone Not Found");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
    public Long getCountOfAllZones() {
        return zoneDao.countAllZones();
    }

}

