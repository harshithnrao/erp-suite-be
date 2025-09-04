package com.ahgg.erp.fin.dao;

import com.ahgg.erp.fin.model.Budget;
import com.ahgg.erp.fin.model.GeneralLedger;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BudgetDao extends JpaRepository<Budget,Long> {
    List<Budget> findByDeletedAtIsNull();

    Optional<Budget> findByIdAndDeletedAtIsNull(Long id);

    Long countByDeletedAtIsNull();
}
