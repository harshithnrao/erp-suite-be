package com.ahgg.erp.fin.dao;

import com.ahgg.erp.fin.model.APAccount;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface APAccountDao extends JpaRepository<APAccount, Long> {
    List<APAccount> findByDeletedAtIsNull();

    Optional<APAccount> findByIdAndDeletedAtIsNull(Long id);

    @Query("SELECT i FROM APAccount i WHERE i.vendor.id= :vendor AND i.deletedAt IS NULL")
    List<APAccount> findByVendorIdAndDeletedAtIsNull(@Param("vendor") Long id);

    /*@Query("SELECT COALESCE(SUM(a.payableAmount), 0) FROM APAccount a WHERE a.deletedAt IS NULL")
    Double calculateTotalPayableAmount();*/

    Long countByDeletedAtIsNull();
}
