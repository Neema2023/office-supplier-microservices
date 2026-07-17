package com.officesupplier.orderservice.service.impl;

import com.officesupplier.orderservice.dto.request.OrderItemRequest;
import com.officesupplier.orderservice.dto.request.OrderRequest;
import com.officesupplier.orderservice.dto.response.OrderResponse;
import com.officesupplier.orderservice.entity.Order;
import com.officesupplier.orderservice.entity.OrderItem;
import com.officesupplier.orderservice.entity.OrderStatus;
import com.officesupplier.orderservice.exception.OrderNotFoundException;
import com.officesupplier.orderservice.mapper.OrderMapper;
import com.officesupplier.orderservice.repository.OrderRepository;
import com.officesupplier.orderservice.service.OrderService;
import com.officesupplier.orderservice.util.AppConstants;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final OrderMapper orderMapper;

    @Override
    public OrderResponse createOrder(OrderRequest request) {

        Order order = new Order();

        order.setCustomerName(request.getCustomerName());
        order.setCustomerEmail(request.getCustomerEmail());
        order.setDeliveryAddress(request.getDeliveryAddress());
        order.setStatus(OrderStatus.PENDING);

        List<OrderItem> items = new ArrayList<>();
        BigDecimal total = BigDecimal.ZERO;

        for (OrderItemRequest itemRequest : request.getItems()) {

            // Temporary values (until Product Service is integrated)
            BigDecimal price = BigDecimal.valueOf(1000);

            OrderItem item = OrderItem.builder()
                    .productId(itemRequest.getProductId())
                    .productName("Product " + itemRequest.getProductId())
                    .quantity(itemRequest.getQuantity())
                    .unitPrice(price)
                    .subtotal(
                            price.multiply(
                                    BigDecimal.valueOf(itemRequest.getQuantity())
                            )
                    )
                    .order(order)
                    .build();

            total = total.add(item.getSubtotal());
            items.add(item);
        }

        order.setItems(items);
        order.setTotalAmount(total);

        Order savedOrder = orderRepository.save(order);

        return orderMapper.toResponse(savedOrder);
    }

    @Override
    public List<OrderResponse> getAllOrders() {
        return orderRepository.findAll()
                .stream()
                .map(orderMapper::toResponse)
                .toList();
    }

    @Override
    public OrderResponse getOrderById(Long id) {

        Order order = orderRepository.findById(id)
                .orElseThrow(() ->
                        new OrderNotFoundException(AppConstants.ORDER_NOT_FOUND));

        return orderMapper.toResponse(order);
    }

    @Override
    public List<OrderResponse> getOrdersByStatus(OrderStatus status) {
        return orderRepository.findByStatus(status)
                .stream()
                .map(orderMapper::toResponse)
                .toList();
    }

    @Override
    public OrderResponse updateOrderStatus(Long id, OrderStatus status) {

        Order order = orderRepository.findById(id)
                .orElseThrow(() ->
                        new OrderNotFoundException(AppConstants.ORDER_NOT_FOUND));

        order.setStatus(status);

        return orderMapper.toResponse(orderRepository.save(order));
    }

    @Override
    public void deleteOrder(Long id) {

        Order order = orderRepository.findById(id)
                .orElseThrow(() ->
                        new OrderNotFoundException(AppConstants.ORDER_NOT_FOUND));

        orderRepository.delete(order);
    }
}