package com.ahgg.erp.scm.dao;

import com.ahgg.erp.scm.model.ServiceOrderDetail;
import lombok.Data;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ServiceOrderDetailDao extends JpaRepository<ServiceOrderDetail, Long> {
    Optional<ServiceOrderDetail> findByIdAndDeletedAtIsNull(Long id);

    List<ServiceOrderDetail> findByDeletedAtIsNull();

    List<ServiceOrderDetail> findByServiceOrderIdAndDeletedAtIsNull(Long id);
}
