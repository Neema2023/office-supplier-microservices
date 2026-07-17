package com.officesupplier.orderservice.service;

import com.officesupplier.orderservice.dto.request.OrderRequest;
import com.officesupplier.orderservice.dto.response.OrderResponse;
import com.officesupplier.orderservice.entity.OrderStatus;

import java.util.List;

public interface OrderService {

    OrderResponse createOrder(OrderRequest request);

    List<OrderResponse> getAllOrders();

    OrderResponse getOrderById(Long id);

    List<OrderResponse> getOrdersByStatus(OrderStatus status);

    OrderResponse updateOrderStatus(Long id, OrderStatus status);

    void deleteOrder(Long id);

}