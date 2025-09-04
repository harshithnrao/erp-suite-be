package com.ahgg.erp.fin.dao;

import com.ahgg.erp.fin.model.APPOTransaction;
import com.ahgg.erp.fin.model.ARAccount;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface APPOTransactionDao extends JpaRepository<APPOTransaction, Long> {
    List<APPOTransaction> findByDeletedAtIsNull();

    Optional<APPOTransaction> findByIdAndDeletedAtIsNull(Long id);

    @Query("SELECT i FROM APPOTransaction i WHERE i.apAccount.id= :apAccount AND i.deletedAt IS NULL")
    List<APPOTransaction> findByAPAccountIdAndDeletedAtIsNull(@Param("apAccount") Long id);

    @Query("SELECT i FROM APPOTransaction i WHERE i.purchaseOrder.id= :purchaseOrder AND i.deletedAt IS NULL")
    List<APPOTransaction> findByPOIdAndDeletedAtIsNull(@Param("purchaseOrder") Long id);

    @Query("SELECT COUNT(t) FROM APPOTransaction t WHERE t.transactionDate = CURRENT_DATE")
    Long countTodayTransactions();
    /*@Query("SELECT COALESCE(SUM(p.amountPaid), 0) FROM APPOTransaction p WHERE p.deletedAt IS NULL")
    Double calculateTotalPayableAmount();*/

    @Query("SELECT COALESCE(SUM(t.pendingAmount), 0) FROM APPOTransaction t WHERE t.deletedAt IS NULL")
    Double calculateTotalPayableAmount();
    @Query("SELECT COALESCE(SUM(t.totalAmount), 0) FROM APPOTransaction t WHERE t.deletedAt IS NULL")
    Double calculateTotalOutflow();


    Long countByDeletedAtIsNull();
}
