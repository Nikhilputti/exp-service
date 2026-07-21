package com.example.payment_microservice.exceptions;

public class PaymentAlreadyRefundException extends RuntimeException {

    public PaymentAlreadyRefundException(String message){
        super(message);


    }
}
