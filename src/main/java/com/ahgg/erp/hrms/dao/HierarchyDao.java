package com.ahgg.erp.hrms.dao;

import com.ahgg.erp.hrms.model.Hierarchy;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface HierarchyDao extends JpaRepository<Hierarchy, Long> {

    List<Hierarchy> findByDeletedAtIsNull();

    Optional<Hierarchy> findByIdAndDeletedAtIsNull(Long id);
}
