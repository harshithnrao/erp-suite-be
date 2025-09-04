package com.ahgg.erp.scm.dao;

import com.ahgg.erp.scm.model.PurchaseOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface PurchaseOrderDao extends JpaRepository<PurchaseOrder, Long> {

    List<PurchaseOrder> findByDeletedAtIsNull();

    Optional<PurchaseOrder> findByIdAndDeletedAtIsNull(Long id);

//    List<PurchaseOrder> findByItemCode(String code);

    @Query("SELECT p FROM PurchaseOrder p WHERE p.itemCode.code= :itemCode AND p.deletedAt IS NULL")
    List<PurchaseOrder> findByItemCodeAndDeletedAtIsNull(@Param("itemCode") String itemCode);

    List<PurchaseOrder> findByVendorIdAndDeletedAtIsNull(Long id);
    @Query("SELECT COUNT(po) FROM PurchaseOrder po WHERE po.deletedAt IS NULL")
    Long countAllPurchaseOrders();


}
