package com.ahgg.erp.fin.dao;

import com.ahgg.erp.fin.model.Invoice;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface InvoiceDao extends JpaRepository<Invoice, Long> {
    List<Invoice> findByDeletedAtIsNull();

    Optional<Invoice> findByIdAndDeletedAtIsNull(Long id);

    @Query("SELECT i FROM Invoice i WHERE i.order.id= :order AND i.deletedAt IS NULL")
    List<Invoice> findByOrderIdAndDeletedAtIsNull(@Param("order") Long id);

    Long countByDeletedAtIsNull();
    @Query("SELECT COALESCE(SUM(i.taxAmount), 0) FROM Invoice i WHERE i.deletedAt IS NULL")
    Double calculateTotalTaxAmount();

}
