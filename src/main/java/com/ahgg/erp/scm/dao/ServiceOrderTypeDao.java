package com.ahgg.erp.scm.dao;

import com.ahgg.erp.scm.model.ServiceOrderType;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ServiceOrderTypeDao extends JpaRepository<ServiceOrderType, Long> {
    Optional<ServiceOrderType> findByIdAndDeletedAtIsNull(Long id);

    List<ServiceOrderType> findByDeletedAtIsNull();
}

