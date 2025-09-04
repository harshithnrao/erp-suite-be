package com.ahgg.erp.fin.service;

import com.ahgg.erp.fin.dao.APAccountDao;
import com.ahgg.erp.fin.dao.APPOTransactionDao;
import com.ahgg.erp.fin.dao.APSOTransactionDao;
import com.ahgg.erp.fin.dao.ARTransactionDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TransactionService {

    @Autowired
    private APPOTransactionDao appoTransactionDao;

    @Autowired
    private APSOTransactionDao apsoTransactionDao;

    @Autowired
    private ARTransactionDao arTransactionDao;

    @Autowired
    private APAccountDao apAccountDao;

    public Long getTotalTransactionsForToday() {
        Long appoCount = appoTransactionDao.countTodayTransactions();
        Long apsoCount = apsoTransactionDao.countTodayTransactions();
        Long arCount = arTransactionDao.countTodayTransactions();

        return appoCount + apsoCount + arCount;
    }
    /*public Double getTotalPayableAmount() {
        Double apAccountPayable = apAccountDao.calculateTotalPayableAmount();
        //Double appoPayable = appoTransactionDao.calculateTotalPayableAmount();
        //Double apsoPayable = apsoTransactionDao.calculateTotalPayableAmount();

        return  apAccountPayable;
    }*/
    public Double getTotalPayableAmount() {
        Double appoPayable = appoTransactionDao.calculateTotalPayableAmount();
        Double apsoPayable = apsoTransactionDao.calculateTotalPayableAmount();

        return appoPayable + apsoPayable;
    }
    public Double getTotalReceivableAmount() {
        return arTransactionDao.calculateTotalReceivableAmount();
    }
    public Double getTotalInflow() {
        return arTransactionDao.calculateTotalInflow();
    }

    public Double getTotalOutflow() {
        Double appoOutflow = appoTransactionDao.calculateTotalOutflow();
        Double apsoOutflow = apsoTransactionDao.calculateTotalOutflow();
        return appoOutflow + apsoOutflow;
    }

}
