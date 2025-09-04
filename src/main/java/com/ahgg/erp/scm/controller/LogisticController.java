package com.ahgg.erp.scm.controller;

import com.ahgg.erp.scm.dto.LogisticDto;
import com.ahgg.erp.scm.dto.LogisticCountDto;
import com.ahgg.erp.scm.dto.LogisticPriceDto;
import com.ahgg.erp.scm.service.LogisticService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/logistics")
@CrossOrigin("*")
public class LogisticController {

    @Autowired
    private LogisticService logisticService;

    @PostMapping
    public ResponseEntity<LogisticDto> createLogistic(@RequestBody LogisticDto logisticDto) {
        return logisticService.createLogistic(logisticDto);
    }

    @GetMapping
    public ResponseEntity<List<LogisticDto>> readAllLogistics() {
        return logisticService.readAllLogistics();
    }

    @GetMapping("/{id}")
    public ResponseEntity<LogisticDto> readLogistic(@PathVariable Long id) {
        return logisticService.readLogistic(id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<LogisticDto> updateLogistic(@PathVariable Long id, @RequestBody LogisticDto logisticDto) {
        return logisticService.updateLogistic(id, logisticDto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<LogisticDto> softDeleteLogistic(@PathVariable Long id) {
        return logisticService.softDeleteLogistic(id);
    }
    @GetMapping("/count")
    public ResponseEntity<LogisticCountDto> getAllLogisticCount() {
        Long logisticCount = logisticService.getCountOfAllLogistic();
        LogisticCountDto response = new LogisticCountDto("Total logistic", logisticCount);
        return ResponseEntity.ok(response);
    }
    @GetMapping("/count/total-price")
    public ResponseEntity<LogisticPriceDto> getTotalPriceOfLogistic() {
        Double totalPrice = logisticService.getTotalPriceOfLogistic();
        LogisticPriceDto response = new LogisticPriceDto("Total price of logistic", totalPrice);
        return ResponseEntity.ok(response);
    }

}
