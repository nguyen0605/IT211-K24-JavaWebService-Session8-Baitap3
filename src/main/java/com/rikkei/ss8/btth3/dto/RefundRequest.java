package com.rikkei.ss8.btth3.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;

public record RefundRequest(
        @NotBlank(message = "transactionCode không được để trống")
        @Pattern(regexp = "^TXN[0-9]{3,10}$", message = "transactionCode không hợp lệ (ví dụ: TXN999)")
        String transactionCode,
        @Positive(message = "amount phải lớn hơn 0")
        Double amount
) {
}

