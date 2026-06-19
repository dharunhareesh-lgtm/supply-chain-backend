package com.scms.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.scms.entity.Order;

public interface OrderRepository
        extends JpaRepository<Order, Integer> {

    List<Order> findByCustomerName(
            String customerName);
    
    List<Order> findByStatus(String status);
}