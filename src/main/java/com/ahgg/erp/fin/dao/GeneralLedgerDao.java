package com.ahgg.erp.fin.dao;

import com.ahgg.erp.fin.model.ARAccount;
import com.ahgg.erp.fin.model.GeneralLedger;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface GeneralLedgerDao extends JpaRepository<GeneralLedger, Long> {
    List<GeneralLedger> findByDeletedAtIsNull();

    Optional<GeneralLedger> findByIdAndDeletedAtIsNull(Long id);

    Long countByDeletedAtIsNull();
}
