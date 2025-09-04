package com.ahgg.erp.scm.dao;

import com.ahgg.erp.scm.model.LogisticDetail;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface LogisticDetailDao extends JpaRepository<LogisticDetail,Long> {

    List<LogisticDetail> findByDeletedAtIsNull();

    Optional<LogisticDetail> findByIdAndDeletedAtIsNull(Long id);

    List<LogisticDetail> findByLogisticIdAndDeletedAtIsNull(Long id);
}
