package com.vpnshop.service;

import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class PaymentService {
    public String createPaymentSession(String userEmail, String planName, double amount) {
        return UUID.randomUUID().toString();
    }

    public boolean verifyPayment(String paymentSessionId) {
        return true;
    }
}
