package com.rikkei.ss8.btth3.service.impl;

import com.rikkei.ss8.btth3.support.security.RequireManagerApproval;
import com.rikkei.ss8.btth3.support.security.RequireOtp;
import com.rikkei.ss8.btth3.entity.Transaction;
import com.rikkei.ss8.btth3.repository.TransactionRepository;
import com.rikkei.ss8.btth3.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PaymentServiceImpl implements PaymentService {
    private final TransactionRepository transactionRepository;

    @Override
    public Transaction processDomesticPayment(double amount, String currency) {
        return save("DOMESTIC", amount, currency);
    }

    @Override
    @RequireOtp
    public Transaction processInternationalPayment(double amount, String currency) {
        return save("INTERNATIONAL", amount, currency);
    }

    @Override
    @RequireManagerApproval
    public Transaction processRefund(String transactionCode, double amount) {
        Transaction txn = new Transaction();
        txn.setTransactionCode(transactionCode);
        txn.setAmount(amount);
        txn.setCurrency("N/A");
        txn.setType("REFUND");
        return transactionRepository.save(txn);
    }

    private Transaction save(String type, double amount, String currency) {
        Transaction txn = new Transaction();
        txn.setTransactionCode("TXN-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase());
        txn.setAmount(amount);
        txn.setCurrency(currency);
        txn.setType(type);
        return transactionRepository.save(txn);
    }
}

