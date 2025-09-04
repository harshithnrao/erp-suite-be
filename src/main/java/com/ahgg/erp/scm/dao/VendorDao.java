package com.ahgg.erp.scm.dao;

import com.ahgg.erp.scm.model.Vendor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;
import java.util.Optional;

@Repository
public interface VendorDao extends JpaRepository<Vendor, Long> {

    List<Vendor> findByDeletedAtIsNull();

    @Query("SELECT COUNT(v) FROM Vendor v WHERE v.deletedAt IS NULL")
    Long countAllVendors();

    Optional<Vendor> findByIdAndDeletedAtIsNull(Long id);
}
