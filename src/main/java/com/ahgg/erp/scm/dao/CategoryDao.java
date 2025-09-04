package com.ahgg.erp.scm.dao;

import com.ahgg.erp.scm.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CategoryDao extends JpaRepository<Category, Long> {

    // Fetch all categories that are not soft-deleted
    List<Category> findByDeletedAtIsNull();

    // Fetch a category by ID ensuring it's not soft-deleted
    Optional<Category> findByIdAndDeletedAtIsNull(Long id);

    // Fetch a category by code ensuring it's not soft-deleted
    Optional<Category> findByCodeAndDeletedAtIsNull(String code);

    // Check if a category exists by code (including soft-deleted ones)
    boolean existsByCode(String code);

    // Check if a category exists by code and ensure it is not soft-deleted
    boolean existsByCodeAndDeletedAtIsNull(String code);
    @Query("SELECT COUNT(c) FROM Category c WHERE c.deletedAt IS NULL")
    Long countAllCategories();

}

