package com.ahgg.erp.scm.service;

import com.ahgg.erp.scm.dao.DistributionCenterDao;
import com.ahgg.erp.scm.model.DistributionCenter;
import com.ahgg.erp.scm.model.Logistic;
import jakarta.transaction.Transactional;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.net.URI;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class DistributionCenterService {

    @Autowired
    DistributionCenterDao distributionCenterDao;

    @Autowired
    LogisticService logisticService;

    public Long getCountOfAllDistributionCenters() {
        return distributionCenterDao.countAllDistributionCenters();
    }



    public ResponseEntity<DistributionCenter> createDistributionCenter(DistributionCenter distributionCenter) {
        DistributionCenter savedCenter = distributionCenterDao.save(distributionCenter);
        System.out.println("createdDistributionCenter: " + savedCenter);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedCenter);
    }

    public ResponseEntity<List<DistributionCenter>> readAllDistributionCenters() {
        List<DistributionCenter> distributionCenterList = distributionCenterDao.findByDeletedAtIsNull();
        System.out.println("ListOfDistributionCenters: " + distributionCenterList);
        return ResponseEntity.status(HttpStatus.OK).body(distributionCenterList);
    }

    public ResponseEntity<DistributionCenter> readDistributionCenter(Long id) {
        try {
            DistributionCenter distributionCenter = distributionCenterDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(RuntimeException::new);
            System.out.println("distributionCenter: " + distributionCenter);
            return ResponseEntity.status(HttpStatus.OK).body(distributionCenter);
        } catch (RuntimeException e) {
            System.out.println("DistributionCenter not found");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    public ResponseEntity<DistributionCenter> updateDistributionCenter(Long id, DistributionCenter distributionCenter) {
        try {
            DistributionCenter existingCenter = distributionCenterDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(RuntimeException::new);
            BeanUtils.copyProperties(distributionCenter, existingCenter, "id", "createdAt", "createdBy");
            DistributionCenter updatedCenter = distributionCenterDao.save(existingCenter);
            System.out.println("updatedDistributionCenter: " + updatedCenter);
            return ResponseEntity.status(HttpStatus.OK).body(updatedCenter);
        } catch (RuntimeException e) {
            System.out.println("DistributionCenter not found");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
    @Transactional
    public ResponseEntity<DistributionCenter> deleteDistributionCenter(Long id) {
        try {
            DistributionCenter distributionCenter = distributionCenterDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(RuntimeException::new);
            distributionCenter.setDeletedAt(LocalDateTime.now());
            DistributionCenter updatedDS = distributionCenterDao.save(distributionCenter);
            System.out.println("deletedDistributionCenter: " + updatedDS);

            List<Logistic> logistics=logisticService.getLogisticsByDSId(id);
            logistics.forEach(logistic -> logisticService.softDeleteLogistic(logistic.getId()));

            return ResponseEntity.status(HttpStatus.OK).body(updatedDS);
        } catch (RuntimeException e) {
            System.out.println("DistributionCenter Not Found");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }


}

