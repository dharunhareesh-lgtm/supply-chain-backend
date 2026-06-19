package com.scms.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.scms.entity.Order;
import com.scms.repository.OrderRepository;
import com.scms.entity.Product;
import com.scms.repository.ProductRepository;
@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;
    
    @Autowired
    private ProductRepository productRepository;

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public Order getOrderById(int id) {
        return orderRepository.findById(id).orElse(null);
    }

    public Order addOrder(Order order) {
        return orderRepository.save(order);
    }

    public Order updateOrder(Order order) {

        Order existingOrder =
                orderRepository.findById(
                        order.getOrderId())
                        .orElse(null);

        if (existingOrder != null
                &&
                existingOrder.getStatus()
                        .equals("Pending")
                &&
                order.getStatus()
                        .equals("Processing")) {

            Product product =
                    productRepository
                            .findByProductName(
                                    order.getProductName());

            if (product != null) {

                int newStock =
                        product.getStock()
                        - order.getQuantity();

                product.setStock(newStock);

                productRepository.save(
                        product);
            }
        }

        return orderRepository.save(order);
    }

    public void deleteOrder(int id) {
        orderRepository.deleteById(id);
    }
    
    public List<Order> getOrdersByCustomer(
            String customerName) {

        return orderRepository.findByCustomerName(
                        customerName);
    }
    
    public List<Order> getOrdersByStatus(
            String status) {

        return orderRepository
                .findByStatus(status);
    }
}