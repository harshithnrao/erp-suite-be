package com.ahgg.erp.scm.controller;

import com.ahgg.erp.scm.dto.CategoryCountDto;
import com.ahgg.erp.scm.model.Category;
import com.ahgg.erp.scm.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/categories")
@CrossOrigin("*")
public class CategoryController {

    @Autowired
    private CategoryService categoryService;

    @PostMapping
    public ResponseEntity<Category> createCategory(@RequestBody Category category) {
        return categoryService.createCategory(category);
    }

    @GetMapping
    public ResponseEntity<List<Category>> readAllCategories() {
        return categoryService.readAllCategories();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Category> readCategory(@PathVariable Long id) {
        return categoryService.readCategory(id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Category> updateCategory(@PathVariable Long id, @RequestBody Category category) {
        return categoryService.updateCategory(id, category);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Category> softDeleteCategory(@PathVariable Long id) {
        return categoryService.softDeleteCategory(id);
    }

    @GetMapping("/count")
    public ResponseEntity<CategoryCountDto> getAllCategoriesCount() {
        Long categoryCount = categoryService.getCountOfAllCategories();
        CategoryCountDto response = new CategoryCountDto("Total categories", categoryCount);
        return ResponseEntity.ok(response);
    }

}
