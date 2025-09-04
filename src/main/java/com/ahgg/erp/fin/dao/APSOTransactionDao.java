package com.ahgg.erp.fin.dao;

import com.ahgg.erp.fin.model.APPOTransaction;
import com.ahgg.erp.fin.model.APSOTransaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface APSOTransactionDao extends JpaRepository<APSOTransaction,Long> {
    List<APSOTransaction> findByDeletedAtIsNull();

    Optional<APSOTransaction> findByIdAndDeletedAtIsNull(Long id);

    @Query("SELECT i FROM APSOTransaction i WHERE i.apAccount.id= :apAccount AND i.deletedAt IS NULL")
    List<APSOTransaction> findByAPAccountIdAndDeletedAtIsNull(@Param("apAccount") Long id);

    @Query("SELECT i FROM APSOTransaction i WHERE i.serviceOrder.id= :serviceOrder AND i.deletedAt IS NULL")
    List<APSOTransaction> findBySOIdAndDeletedAtIsNull(@Param("serviceOrder") Long id);

    @Query("SELECT COUNT(t) FROM APSOTransaction t WHERE t.transactionDate = CURRENT_DATE")
    Long countTodayTransactions();
    /*@Query("SELECT COALESCE(SUM(s.amountPaid), 0) FROM APSOTransaction s WHERE s.deletedAt IS NULL")
    Double calculateTotalPayableAmount();*/

    @Query("SELECT COALESCE(SUM(t.pendingAmount), 0) FROM APSOTransaction t WHERE t.deletedAt IS NULL")
    Double calculateTotalPayableAmount();
    @Query("SELECT COALESCE(SUM(t.totalAmount), 0) FROM APSOTransaction t WHERE t.deletedAt IS NULL")
    Double calculateTotalOutflow();

    Long countByDeletedAtIsNull();
}
