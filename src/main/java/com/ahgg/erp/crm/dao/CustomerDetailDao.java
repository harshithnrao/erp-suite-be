package com.ahgg.erp.crm.dao;

import com.ahgg.erp.crm.model.CustomerDetail;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CustomerDetailDao extends JpaRepository<CustomerDetail, Long> {
    List<CustomerDetail> findByDeletedAtIsNull();

    Optional<CustomerDetail> findByIdAndDeletedAtIsNull(Long id);

    @Query("SELECT i FROM CustomerDetail i WHERE i.customer.id = :customer AND i.deletedAt IS NULL")
    List<CustomerDetail> findByCustomerIdAndDeletedAtIsNull(@Param("customer") Long id);


}
