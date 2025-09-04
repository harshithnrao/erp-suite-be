package com.ahgg.erp.hrms.dao;

import com.ahgg.erp.hrms.model.Department;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface DepartmentDao extends JpaRepository<Department, Long> {

    List<Department> findByDeletedAtIsNull();

    Optional<Department> findByIdAndDeletedAtIsNull(Long id);

    Long countByDeletedAtIsNull();

    @Query("SELECT COUNT(d) FROM Department d WHERE d.deletedAt IS NULL")
    Long countAllDepartments();

}
