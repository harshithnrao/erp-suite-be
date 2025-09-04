package com.ahgg.erp.crm.dao;

import com.ahgg.erp.crm.model.Feedback;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface FeedbackDao extends JpaRepository<Feedback,Long> {

    List<Feedback> findByDeletedAtIsNull();

    Optional<Feedback> findByIdAndDeletedAtIsNull(Long id);

    @Query("SELECT i FROM Feedback i WHERE i.lead.id = :lead AND i.deletedAt IS NULL")
    List<Feedback> findByLeadIdAndDeletedAtIsNull(@Param("lead") Long id);
}
