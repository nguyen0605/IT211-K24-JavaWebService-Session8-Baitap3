package com.rikkei.ss8.btth3.service;

import com.rikkei.ss8.btth3.entity.Transaction;

public interface PaymentService {
    Transaction processDomesticPayment(double amount, String currency);

    Transaction processInternationalPayment(double amount, String currency);

    Transaction processRefund(String transactionCode, double amount);
}

