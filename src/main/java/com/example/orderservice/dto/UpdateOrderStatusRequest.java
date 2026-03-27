package com.example.orderservice.dto;

import com.example.orderservice.model.OrderStatus;
import javax.validation.constraints.NotNull;
import lombok.Data;

@Data
public class UpdateOrderStatusRequest {

    @NotNull(message = "status is mandatory")
    private OrderStatus status;
}
