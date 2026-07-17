package com.officesupplier.orderservice.repository;

import com.officesupplier.orderservice.entity.Order;
import com.officesupplier.orderservice.entity.OrderStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {

    List<Order> findByStatus(OrderStatus status);

    List<Order> findByCustomerEmail(String customerEmail);

    List<Order> findByCustomerNameContainingIgnoreCase(String customerName);

}