package com.example.payment_microservice.controller;

import com.example.payment_microservice.dto.PaymentRequest;
import com.example.payment_microservice.dto.PaymentResponse;
import com.example.payment_microservice.dto.RefundRequest;
import com.example.payment_microservice.dto.RefundResponse;
import com.example.payment_microservice.service.PaymentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/payments")
public class PaymentController {

    private final PaymentService paymentService;


    @PostMapping("/process")
    public ResponseEntity<PaymentResponse> processPayment
            (@Valid @RequestBody PaymentRequest request) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(paymentService.processPayment(request));


    }
// git
    @GetMapping("/{paymentId}")
    public ResponseEntity<PaymentResponse> getPayment(@PathVariable Long paymentId){

        return ResponseEntity.ok(paymentService.getPayment(paymentId));

    }

    @PostMapping("/refund")
    public ResponseEntity<RefundResponse> refund(@RequestBody RefundRequest request){

        return ResponseEntity.ok(paymentService.refundPayment(request));


    }






}
