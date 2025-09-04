package com.ahgg.erp.scm.dao;

import com.ahgg.erp.scm.model.Logistic;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface LogisticDao extends JpaRepository<Logistic, Long> {
    List<Logistic> findByDeletedAtIsNull();

    Optional<Logistic> findByIdAndDeletedAtIsNull(Long id);

    @Query("SELECT i FROM Logistic i WHERE i.item.code= :item AND i.deletedAt IS NULL")
    List<Logistic> findByItemCodeAndDeletedAtIsNull(@Param("item") String code);

    List<Logistic> findByDistributionCenterIdAndDeletedAtIsNull(Long id);

    List<Logistic> findByVendorIdAndDeletedAtIsNull(Long id);

    @Query("SELECT COUNT(l) FROM Logistic l WHERE l.deletedAt IS NULL")
    Long countAllLogistic();
    @Query("SELECT COALESCE(SUM(l.price), 0) FROM Logistic l WHERE l.deletedAt IS NULL")
    Double calculateTotalPriceOfLogistic();

}
