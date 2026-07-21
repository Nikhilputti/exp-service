package com.example.payment_microservice.exceptions;

public class ResourseNotFoundException extends Exception {

    public ResourseNotFoundException(String message){
        super(message);
    }
}
