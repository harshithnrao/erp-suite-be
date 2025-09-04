package com.ahgg.erp.crm.dao;

import com.ahgg.erp.crm.model.Contract;
import com.ahgg.erp.crm.model.ContractDetail;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ContractDetailDao extends JpaRepository<ContractDetail,Long> {
    List<ContractDetail> findByDeletedAtIsNull();

    Optional<ContractDetail> findByIdAndDeletedAtIsNull(Long id);

    @Query("SELECT i FROM ContractDetail i WHERE i.contract.id =  :contract AND i.deletedAt IS NULL")
    List<ContractDetail> findByContractIdAndDeletedAtIsNull(@Param("contract") Long id);
}
