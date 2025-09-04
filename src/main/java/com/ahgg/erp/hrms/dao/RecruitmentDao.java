package com.ahgg.erp.hrms.dao;

import com.ahgg.erp.hrms.model.Recruitment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface RecruitmentDao extends JpaRepository<Recruitment, Long> {

    List<Recruitment> findByDeletedAtIsNull();

    Optional<Recruitment> findByIdAndDeletedAtIsNull(Long id);

    @Query("SELECT i FROM Recruitment i WHERE i.department.id = :department AND i.deletedAt IS NULL")
    List<Recruitment> findByDepartmentIdAndDeletedAtIsNull(@Param("department") Long id);
}
