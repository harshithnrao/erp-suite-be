package com.ahgg.erp.scm.dao;

import com.ahgg.erp.scm.model.RateSheet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface RateSheetDao extends JpaRepository<RateSheet, Long> {
    List<RateSheet> findByDeletedAtIsNull();

    Optional<RateSheet> findByIdAndDeletedAtIsNull(Long id);

    List<RateSheet> findByCustomerIdAndDeletedAtIsNull(Long customerId);

    List<RateSheet> findByZoneCodeAndDeletedAtIsNull(String zoneCode);

    @Query("SELECT rs FROM RateSheet rs WHERE rs.item.code = :itemCode AND rs.deletedAt IS NULL")
    List<RateSheet> findByItemCodeAndDeletedAtIsNull(@Param("itemCode") String itemCode);
}
