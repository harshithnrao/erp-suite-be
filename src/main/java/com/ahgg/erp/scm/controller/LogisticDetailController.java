package com.ahgg.erp.scm.controller;

import com.ahgg.erp.scm.dto.LogisticDetailDto;
import com.ahgg.erp.scm.model.LogisticDetail;
import com.ahgg.erp.scm.service.LogisticDetailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/logistic-details")
public class LogisticDetailController {

    @Autowired
    private LogisticDetailService logisticDetailService;

    @PostMapping
    public ResponseEntity<LogisticDetailDto> createLogisticDetail(@RequestBody LogisticDetailDto logisticDetailDto) {
        return logisticDetailService.createLogisticDetail(logisticDetailDto);
    }


    @GetMapping
    public ResponseEntity<List<LogisticDetailDto>> getAllLogisticDetails() {
        return logisticDetailService.getAllLogisticDetails();
    }

    @GetMapping("/{id}")
    public ResponseEntity<LogisticDetailDto> getLogisticDetailById(@PathVariable Long id) {
        return logisticDetailService.getLogisticDetailById(id);
    }


    @PutMapping("/{id}")
    public ResponseEntity<LogisticDetailDto> updateLogisticDetail(@PathVariable Long id, @RequestBody LogisticDetailDto logisticDetailDto) {
        return logisticDetailService.updateLogisticDetail(id, logisticDetailDto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<LogisticDetailDto> softDeleteLogisticDetail(@PathVariable Long id) {
        return logisticDetailService.softDeleteLogisticDetail(id);
    }
}
