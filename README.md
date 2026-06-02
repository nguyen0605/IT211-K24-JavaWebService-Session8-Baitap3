# [Bài tập tổng hợp 3] - Cổng thanh toán đa quốc gia (Multi-national Payment Gateway)

## Mục tiêu
- Chuyển từ Pointcut theo tên hàm sang cơ chế **Custom Annotation** với `@annotation(...)`.
- Tầng Service không chứa `if-else` liên quan đến OTP / chức vụ.

## REST API
### Thanh toán nội địa
`POST /api/payments/domestic`
```json
{ "amount": 500000, "currency": "VND" }
```

### Thanh toán quốc tế (OTP)
`POST /api/payments/international`
- Header: `X-OTP: 123456`
```json
{ "amount": 200, "currency": "USD" }
```

### Hoàn tiền (MANAGER)
`POST /api/payments/refund`
- Header: `X-Role: MANAGER`
```json
{ "transactionCode": "TXN999", "amount": 100 }
```

## Chạy dự án
- Cấu hình MySQL qua `DB_URL`, `DB_USER`, `DB_PASS`
- Run: `mvn spring-boot:run`

