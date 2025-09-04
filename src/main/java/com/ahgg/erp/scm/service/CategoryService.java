package com.ahgg.erp.scm.service;

import com.ahgg.erp.scm.dao.CategoryDao;
import com.ahgg.erp.scm.model.Category;
import com.ahgg.erp.scm.model.Item;
import jakarta.transaction.Transactional;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.net.URI;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class CategoryService {

    @Autowired
    private CategoryDao categoryDao;

    @Autowired
    private ItemService itemService;

    public ResponseEntity<Category> createCategory(Category category) {
        if (categoryDao.existsByCode(category.getCode())) {
            System.out.println("Category code already exists    " + category.getCode());
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }
        Category savedCategory = categoryDao.save(category);
        System.out.println("createdCategory: " + savedCategory);
        return ResponseEntity.created(URI.create("Category")).body(savedCategory);
    }

    public ResponseEntity<List<Category>> readAllCategories() {
        List<Category> categoryList = categoryDao.findByDeletedAtIsNull();
        System.out.println("categoryList: " + categoryList);
        return ResponseEntity.ok(categoryList);
    }

    public ResponseEntity<Category> readCategory(Long id) {
        try {
            Category category = categoryDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(() -> new RuntimeException("Category not found"));
            System.out.println("category: " + category);
            return ResponseEntity.ok(category);
        } catch (RuntimeException e) {
            System.out.println("Category not found");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    public ResponseEntity<Category> updateCategory(Long id, Category category) {
        try {
            Category existingCategory = categoryDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(() -> new RuntimeException("Category not found"));
            BeanUtils.copyProperties(category, existingCategory, "id", "createdAt", "createdBy");
            Category updatedCategory = categoryDao.save(existingCategory);
            System.out.println("updateCategory: " + updatedCategory);
            return ResponseEntity.ok(updatedCategory);
        } catch (RuntimeException e) {
            System.out.println("Category not found");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
    public Long getCountOfAllCategories() {
        return categoryDao.countAllCategories();
    }


    @Transactional
    public ResponseEntity<Category> softDeleteCategory(Long categoryId) {
        try {
            Category category = categoryDao.findByIdAndDeletedAtIsNull(categoryId)
                    .orElseThrow(() -> new RuntimeException("Category not found"));
            category.setDeletedAt(LocalDateTime.now());
            categoryDao.save(category);

            List<Item> items = itemService.getItemsByCategory(category.getCode());
            items.forEach(item -> itemService.softDeleteItem(item.getId()));
            return ResponseEntity.status(HttpStatus.OK).body(category);
        } catch (RuntimeException e) {
            System.out.println("Category not found");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
}
