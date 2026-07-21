package com.example.payment_microservice.service;

import com.example.payment_microservice.dto.PaymentRequest;
import com.example.payment_microservice.dto.PaymentResponse;
import com.example.payment_microservice.dto.RefundRequest;
import com.example.payment_microservice.dto.RefundResponse;
import com.example.payment_microservice.entity.Payment;
import com.example.payment_microservice.enums.PaymentStatus;
import com.example.payment_microservice.exceptions.PaymentAlreadyRefundException;
import com.example.payment_microservice.repository.PaymentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PaymentServiceImpl implements PaymentService {

    private final PaymentRepository paymentRepository;


    @Override
    public PaymentResponse processPayment(PaymentRequest request) {

        String transactionId = UUID.randomUUID().toString();

      //  return null;

        Payment payment = Payment.builder()
                .orderId(request.getOrderId())
                .userId(request.getUserId())
                .amount(request.getAmount())
                .paymentMethod(request.getPaymentMethod())
                .transactionId(transactionId)
                .status(PaymentStatus.SUCCESS)
                .paymentDate(LocalDateTime.now())
                .build();

        paymentRepository.save(payment);

        return map(payment);
    }




    @Override
    public PaymentResponse getPayment(Long paymentId) {

        Payment payment = paymentRepository.findById(paymentId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Payment Not Found"));

        return map(payment);
    }



    @Override
    public List<PaymentResponse> getAllPayments() {

        return  paymentRepository
                .findAll().stream()
                .map(this::map)
                .toList();

    }


    @Override
    public RefundResponse refundPayment(RefundRequest request) {

        Payment payment = paymentRepository.findById(request.getPaymentId())
                .orElseThrow(()->new ResourceNotFoundException("Payment not Found"));


        if(payment.getStatus() == PaymentStatus.REFUNDED) {
            throw new PaymentAlreadyRefundException("payment already refunded");


        }

        payment.setStatus(PaymentStatus.REFUNDED);

        paymentRepository.save(payment);

        return RefundResponse.builder()
                .transactionId(payment.getTransactionId())
                .message("Refund Successfully")
                .build();
    }

    private PaymentResponse map(Payment payment) {

        return PaymentResponse.builder()
                .paymentId(payment.getId())
                .orderId(payment.getOrderId())
                .transactionId(payment.getTransactionId())
                .amount(payment.getAmount())
                .status(payment.getStatus())

                .build();
    }
}
