package com.ahgg.erp.fin.dao;

import com.ahgg.erp.fin.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface OrderDao extends JpaRepository<Order,Long> {
    List<Order> findByDeletedAtIsNull();

    Optional<Order> findByIdAndDeletedAtIsNull(Long id);

    @Query("SELECT i FROM Order i WHERE i.customer.id = :customer AND i.deletedAt IS NULL")
    List<Order> findByCustomerIdAndDeletedAtIsNull(@Param("customer") Long id);
    @Query("SELECT COUNT(o) FROM Order o WHERE o.deletedAt IS NULL")
    Long countAllOrders();

    Long countByDeletedAtIsNull();
}
