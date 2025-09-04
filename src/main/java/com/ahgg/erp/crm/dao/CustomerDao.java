package com.ahgg.erp.crm.dao;

import com.ahgg.erp.crm.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CustomerDao extends JpaRepository<Customer, Long> {
    List<Customer> findByDeletedAtIsNull();

    Optional<Customer> findByIdAndDeletedAtIsNull(Long id);
    @Query("SELECT COUNT(c) FROM Customer c WHERE c.deletedAt IS NULL")
    Long countAllCustomers();

    Optional<Customer> findByEmailAndPassword(String email, String password);

    boolean existsByEmail(String email);
}
