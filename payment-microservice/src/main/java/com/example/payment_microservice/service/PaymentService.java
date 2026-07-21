package com.example.payment_microservice.service;

import com.example.payment_microservice.dto.PaymentRequest;
import com.example.payment_microservice.dto.PaymentResponse;
import com.example.payment_microservice.dto.RefundRequest;
import com.example.payment_microservice.dto.RefundResponse;

import java.util.List;

public interface PaymentService {

    PaymentResponse processPayment(PaymentRequest request);

    PaymentResponse getPayment(Long paymentId);

    List<PaymentResponse> getAllPayments();

    RefundResponse refundPayment(RefundRequest request);



}
