package com.ahgg.erp.crm.dao;

import com.ahgg.erp.crm.model.Lead;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface LeadDao extends JpaRepository<Lead, Long> {

    List<Lead> findByDeletedAtIsNull();

    Optional<Lead> findByIdAndDeletedAtIsNull(Long id);

    @Query("SELECT i FROM Lead i WHERE i.customer.id = :customer AND i.deletedAt IS NULL")
    List<Lead> findByCustomerIdAndDeletedAtIsNull(@Param("customer") Long id);
    @Query("SELECT COUNT(l) FROM Lead l WHERE l.deletedAt IS NULL")
    Long countAllLeads();

}
