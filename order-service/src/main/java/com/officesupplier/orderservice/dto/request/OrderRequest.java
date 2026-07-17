package com.officesupplier.orderservice.dto.request;


import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.util.List;


@Data
public class OrderRequest {


    @NotBlank
    private String customerName;


    @Email
    private String customerEmail;


    @NotBlank
    private String deliveryAddress;


    @Valid
    private List<OrderItemRequest> items;

}