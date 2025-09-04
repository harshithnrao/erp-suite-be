package com.ahgg.erp.scm.dao;

import com.ahgg.erp.scm.model.Category;
import com.ahgg.erp.scm.model.Item;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ItemDao extends JpaRepository<Item, Long> {

    // Fetch all items that are not soft-deleted
    List<Item> findByDeletedAtIsNull();

    @Query("SELECT i FROM Item i WHERE i.categoryCode.code = :categoryCode AND i.deletedAt IS NULL")
    List<Item> findByCategoryCodeAndDeletedAtIsNull(@Param("categoryCode") String categoryCode);

    // Fetch an item by ID ensuring it's not soft-deleted
    Optional<Item> findByIdAndDeletedAtIsNull(Long id);

    // Check if an item exists by code (including soft-deleted ones)
    Boolean existsByCode(String code);

    // Fetch an item by code ensuring it's not soft-deleted
    Optional<Item> findByCodeAndDeletedAtIsNull(String code);

    @Query("SELECT COUNT(i) FROM Item i WHERE i.deletedAt IS NULL")
    Long countAllItems();

}

