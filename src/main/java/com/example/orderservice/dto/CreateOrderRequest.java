package com.example.orderservice.dto;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Positive;
import lombok.Data;

@Data
public class CreateOrderRequest {

    @NotBlank(message = "customerName is mandatory")
    private String customerName;

    @NotNull(message = "amount is mandatory")
    @Positive(message = "amount must be greater than 0")
    private Double amount;
}
