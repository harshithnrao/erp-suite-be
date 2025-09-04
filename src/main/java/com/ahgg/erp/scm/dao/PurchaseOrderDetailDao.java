package com.ahgg.erp.scm.dao;

import com.ahgg.erp.scm.model.PurchaseOrderDetail;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PurchaseOrderDetailDao extends JpaRepository<PurchaseOrderDetail,Long> {
    List<PurchaseOrderDetail> findByDeletedAtIsNull();

    Optional<PurchaseOrderDetail> findByIdAndDeletedAtIsNull(Long id);
}
