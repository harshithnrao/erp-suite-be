package com.ahgg.erp.fin.dao;

import com.ahgg.erp.fin.model.ARAccount;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ARAccountDao extends JpaRepository<ARAccount, Long> {
    List<ARAccount> findByDeletedAtIsNull();

    Optional<ARAccount> findByIdAndDeletedAtIsNull(Long id);

    @Query("SELECT i FROM ARAccount i WHERE i.customer.id= :customer AND i.deletedAt IS NULL")
    List<ARAccount> findByCustomerIdAndDeletedAtIsNull(@Param("customer") Long id);


    Long countByDeletedAtIsNull();
}
