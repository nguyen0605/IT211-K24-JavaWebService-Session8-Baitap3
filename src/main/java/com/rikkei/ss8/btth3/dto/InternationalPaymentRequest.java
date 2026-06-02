package com.rikkei.ss8.btth3.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public record InternationalPaymentRequest(
        @Positive(message = "amount phải lớn hơn 0")
        Double amount,
        @NotBlank(message = "currency không được để trống")
        String currency
) {
}

