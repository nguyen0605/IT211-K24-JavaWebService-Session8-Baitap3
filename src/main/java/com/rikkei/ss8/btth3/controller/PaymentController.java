package com.rikkei.ss8.btth3.controller;

import com.rikkei.ss8.btth3.dto.DomesticPaymentRequest;
import com.rikkei.ss8.btth3.dto.InternationalPaymentRequest;
import com.rikkei.ss8.btth3.dto.PaymentResponse;
import com.rikkei.ss8.btth3.dto.RefundRequest;
import com.rikkei.ss8.btth3.service.PaymentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
public class PaymentController {
    private final PaymentService paymentService;

    @PostMapping("/domestic")
    public ResponseEntity<PaymentResponse> domestic(@Valid @RequestBody DomesticPaymentRequest request) {
        var txn = paymentService.processDomesticPayment(request.amount(), request.currency());
        return ResponseEntity.ok(new PaymentResponse(txn.getTransactionCode(), txn.getType()));
    }

    @PostMapping("/international")
    public ResponseEntity<PaymentResponse> international(@Valid @RequestBody InternationalPaymentRequest request) {
        var txn = paymentService.processInternationalPayment(request.amount(), request.currency());
        return ResponseEntity.ok(new PaymentResponse(txn.getTransactionCode(), txn.getType()));
    }

    @PostMapping("/refund")
    public ResponseEntity<PaymentResponse> refund(@Valid @RequestBody RefundRequest request) {
        var txn = paymentService.processRefund(request.transactionCode(), request.amount());
        return ResponseEntity.ok(new PaymentResponse(txn.getTransactionCode(), txn.getType()));
    }
}

