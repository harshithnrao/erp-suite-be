package com.ahgg.erp.crm.dao;

import com.ahgg.erp.crm.model.ContractAddtionalDetail;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ContractAdditionalDetailDao extends JpaRepository<ContractAddtionalDetail,Long> {
    List<ContractAddtionalDetail> findByDeletedAtIsNull();

    Optional<ContractAddtionalDetail> findByIdAndDeletedAtIsNull(Long id);

    @Query("SELECT i FROM ContractAddtionalDetail i WHERE i.contract.id =  :contract AND i.deletedAt IS NULL")
    List<ContractAddtionalDetail> findByContractIdAndDeletedAtIsNull(@Param("contract") Long id);
}
