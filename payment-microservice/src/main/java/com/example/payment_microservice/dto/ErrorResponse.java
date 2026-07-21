package com.example.payment_microservice.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@Builder
public class ErrorResponse {

    private LocalDateTime dateTime;

    private Integer status;

    private String error;

    private String message;

    private String path;

}
