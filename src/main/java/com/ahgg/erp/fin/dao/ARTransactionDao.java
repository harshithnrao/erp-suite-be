package com.ahgg.erp.fin.dao;

import com.ahgg.erp.fin.model.ARTransaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ARTransactionDao extends JpaRepository<ARTransaction, Long> {
    List<ARTransaction> findByDeletedAtIsNull();

    Optional<ARTransaction> findByIdAndDeletedAtIsNull(Long id);

    @Query("SELECT i FROM ARTransaction i WHERE i.arAccount.id= :arAccount AND i.deletedAt IS NULL")
    List<ARTransaction> findByARAccountIdAndDeletedAtIsNull(@Param("arAccount") Long id);

    @Query("SELECT i FROM ARTransaction i WHERE i.order.id= :order AND i.deletedAt IS NULL")
    List<ARTransaction> findByOrderIdAndDeletedAtIsNull(@Param("order") Long id);
    @Query("SELECT COUNT(t) FROM ARTransaction t WHERE t.transactionDate = CURRENT_DATE")
    Long countTodayTransactions();
    @Query("SELECT COALESCE(SUM(t.pendingAmount), 0) FROM ARTransaction t WHERE t.deletedAt IS NULL")
    Double calculateTotalReceivableAmount();
    @Query("SELECT COALESCE(SUM(t.totalAmount), 0) FROM ARTransaction t WHERE t.deletedAt IS NULL")
    Double calculateTotalInflow();

    Long countByDeletedAtIsNull();
}
