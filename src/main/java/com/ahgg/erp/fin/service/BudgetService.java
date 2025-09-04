package com.ahgg.erp.fin.service;

import com.ahgg.erp.fin.dao.BudgetDao;
import com.ahgg.erp.fin.dto.BudgetDto;
import com.ahgg.erp.fin.model.Budget;
import jakarta.transaction.Transactional;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class BudgetService {

    @Autowired
    private BudgetDao budgetDao;

    public ResponseEntity<BudgetDto> createBudget(BudgetDto dto) {
        Budget budget = new Budget();
        BeanUtils.copyProperties(dto, budget, "id", "createdAt");
        Budget createdBudget = budgetDao.save(budget);
        System.out.println("Created Budget: " + createdBudget);
        return ResponseEntity.status(HttpStatus.CREATED).body(convertToDto(createdBudget));
    }

    private BudgetDto convertToDto(Budget budget) {
        BudgetDto dto = new BudgetDto();
        BeanUtils.copyProperties(budget, dto);
        return dto;
    }

    public ResponseEntity<List<BudgetDto>> getAllBudgets() {
        List<BudgetDto> budgets = budgetDao.findByDeletedAtIsNull().stream()
                .map(this::convertToDto)
                .toList();
        System.out.println("Budgets: " + budgets);
        return ResponseEntity.status(HttpStatus.OK).body(budgets);
    }

    public ResponseEntity<BudgetDto> getBudgetById(Long id) {
        try {
            Budget budget = budgetDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(() -> new RuntimeException("Budget Not Found: " + id));
            System.out.println("Budget: " + budget);
            return ResponseEntity.status(HttpStatus.OK).body(convertToDto(budget));
        } catch (RuntimeException e) {
            System.out.println("Budget Not Found: " + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    public ResponseEntity<BudgetDto> updateBudget(Long id, BudgetDto dto) {
        try {
            Budget budget = budgetDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(() -> new RuntimeException("Budget Not Found: " + id));
            BeanUtils.copyProperties(dto, budget, "id", "createdAt", "createdBy");
            Budget updatedBudget = budgetDao.save(budget);
            System.out.println("Updated Budget: " + updatedBudget);
            return ResponseEntity.status(HttpStatus.OK).body(convertToDto(updatedBudget));
        } catch (RuntimeException e) {
            System.out.println("Budget Not Found: " + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    @Transactional
    public ResponseEntity<BudgetDto> softDeleteBudget(Long id) {
        try {
            Budget budget = budgetDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(() -> new RuntimeException("Budget Not Found: " + id));
            budget.setDeletedAt(LocalDateTime.now());
            Budget deletedBudget = budgetDao.save(budget);
            System.out.println("Deleted Budget: " + deletedBudget);
            return ResponseEntity.status(HttpStatus.OK).body(convertToDto(deletedBudget));
        } catch (RuntimeException e) {
            System.out.println("Budget Not Found: " + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    public ResponseEntity<Long> count() {
        return ResponseEntity.status(HttpStatus.OK).body(budgetDao.countByDeletedAtIsNull());
    }
}
