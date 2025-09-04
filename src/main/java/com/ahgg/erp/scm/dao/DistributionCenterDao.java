package com.ahgg.erp.scm.dao;


import com.ahgg.erp.scm.model.DistributionCenter;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;
import java.util.Optional;

@Repository
public interface DistributionCenterDao extends JpaRepository<DistributionCenter, Long> {
    List<DistributionCenter> findByDeletedAtIsNull();
    @Query("SELECT COUNT(dc) FROM DistributionCenter dc WHERE dc.deletedAt IS NULL")
    Long countAllDistributionCenters();

    Optional<DistributionCenter> findByIdAndDeletedAtIsNull(Long id);

}
