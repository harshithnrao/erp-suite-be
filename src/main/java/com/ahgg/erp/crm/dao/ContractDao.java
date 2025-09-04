package com.ahgg.erp.crm.dao;

import com.ahgg.erp.crm.model.Contract;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ContractDao extends JpaRepository<Contract, Long> {

    List<Contract> findByDeletedAtIsNull();

    Optional<Contract> findByIdAndDeletedAtIsNull(Long id);

    @Query("SELECT i FROM Contract i WHERE i.customer.id =  :customer AND i.deletedAt IS NULL")
    List<Contract> findByCustomerIdAndDeletedAtIsNull(@Param("customer") Long id);
    @Query("SELECT COUNT(c) FROM Contract c WHERE c.deletedAt IS NULL")
    Long countAllContracts();

}
