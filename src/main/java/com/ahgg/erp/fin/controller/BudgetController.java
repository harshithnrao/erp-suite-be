package com.ahgg.erp.fin.controller;

import com.ahgg.erp.fin.dto.BudgetDto;
import com.ahgg.erp.fin.service.BudgetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/budgets")
@CrossOrigin("*")
public class BudgetController {

    @Autowired
    private BudgetService budgetService;

    @PostMapping
    public ResponseEntity<BudgetDto> createBudget(@RequestBody BudgetDto budgetDto) {
        return budgetService.createBudget(budgetDto);
    }

    @GetMapping
    public ResponseEntity<List<BudgetDto>> getAllBudgets() {
        return budgetService.getAllBudgets();
    }

    @GetMapping("/{id}")
    public ResponseEntity<BudgetDto> getBudgetById(@PathVariable Long id) {
        return budgetService.getBudgetById(id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<BudgetDto> updateBudget(@PathVariable Long id, @RequestBody BudgetDto budgetDto) {
        return budgetService.updateBudget(id, budgetDto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<BudgetDto> softDeleteBudget(@PathVariable Long id) {
        return budgetService.softDeleteBudget(id);
    }

    @GetMapping("/count")
    public ResponseEntity<Long> count(){
        return budgetService.count();
    }
}
