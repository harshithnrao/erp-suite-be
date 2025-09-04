package com.ahgg.erp.fin.controller;

import com.ahgg.erp.fin.dto.CashflowDto;
import com.ahgg.erp.fin.dto.PayableAmountDto;
import com.ahgg.erp.fin.dto.ReceivableAmountDto;
import com.ahgg.erp.fin.dto.TransactionCountDto;
import com.ahgg.erp.fin.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;
import java.util.HashMap;


@RestController
@RequestMapping("/api/v1/transactions")
@CrossOrigin("*")
public class TransactionController {

    @Autowired
    private TransactionService transactionService;

    @GetMapping("/today/count")
    public ResponseEntity<TransactionCountDto> getTodayTransactionCount() {
        Long totalTransactions = transactionService.getTotalTransactionsForToday();
        TransactionCountDto response = new TransactionCountDto("Total aggregate transactions for today", totalTransactions);
        return ResponseEntity.ok(response);
    }
    @GetMapping("/payable-amount")
    public ResponseEntity<PayableAmountDto> getTotalPayableAmount() {
    Double totalPayable = transactionService.getTotalPayableAmount();
    PayableAmountDto response = new PayableAmountDto("Total payable amount", totalPayable);
    return ResponseEntity.ok(response);
}
    @GetMapping("/receivable-amount")
    public ResponseEntity<ReceivableAmountDto> getTotalReceivableAmount() {
        Double totalReceivable = transactionService.getTotalReceivableAmount();
        ReceivableAmountDto response = new ReceivableAmountDto("Total receivable amount", totalReceivable);
        return ResponseEntity.ok(response);
    }
    @GetMapping("/cashflow/inflow")
    public ResponseEntity<CashflowDto> getTotalInflow() {
        Double inflow = transactionService.getTotalInflow();
        CashflowDto response = new CashflowDto("Total inflow", inflow);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/cashflow/outflow")
    public ResponseEntity<CashflowDto> getTotalOutflow() {
        Double outflow = transactionService.getTotalOutflow();
        CashflowDto response = new CashflowDto("Total outflow", outflow);
        return ResponseEntity.ok(response);
    }

}

