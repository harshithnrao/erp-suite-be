package com.ahgg.erp.scm.dao;

import com.ahgg.erp.scm.model.ServiceOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ServiceOrderDao extends JpaRepository<ServiceOrder,Long> {
    List<ServiceOrder> findByDeletedAtIsNull();

    Optional<ServiceOrder> findByIdAndDeletedAtIsNull(Long id);

    List<ServiceOrder> findByVendorIdAndDeletedAtIsNull(Long id);

    List<ServiceOrder> findByServiceOrderTypeIdAndDeletedAtIsNull(Long id);

    @Query("SELECT i FROM ServiceOrder i WHERE i.item.code= :item AND i.deletedAt IS NULL")
    List<ServiceOrder> findByItemCodeAndDeletedAtIsNull(@Param("item") String code);

    @Query("SELECT COUNT(so) FROM ServiceOrder so WHERE so.deletedAt IS NULL")
    Long countAllServiceOrders();

}
