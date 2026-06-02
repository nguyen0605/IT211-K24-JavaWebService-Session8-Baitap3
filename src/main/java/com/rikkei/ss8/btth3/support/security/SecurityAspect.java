package com.rikkei.ss8.btth3.support.security;

import jakarta.servlet.http.HttpServletRequest;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

@Aspect
@Component
public class SecurityAspect {
    private static final String DEFAULT_OTP = "123456";

    @Before("@annotation(com.rikkei.ss8.btth3.support.security.RequireOtp)")
    public void requireOtp() {
        HttpServletRequest request = currentRequest();
        String otp = request.getHeader("X-OTP");
        if (!DEFAULT_OTP.equals(otp)) {
            throw new SecurityException("OTP không hợp lệ hoặc bị thiếu.");
        }
    }

    @Before("@annotation(com.rikkei.ss8.btth3.support.security.RequireManagerApproval)")
    public void requireManager() {
        HttpServletRequest request = currentRequest();
        String role = request.getHeader("X-Role");
        if (!"MANAGER".equalsIgnoreCase(role)) {
            throw new SecurityException("Chỉ MANAGER mới được phép hoàn tiền.");
        }
    }

    private HttpServletRequest currentRequest() {
        var attrs = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        if (attrs == null) {
            throw new SecurityException("Không đọc được request headers.");
        }
        return attrs.getRequest();
    }
}

