package com.scms.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.scms.entity.Product;

public interface ProductRepository
extends JpaRepository<Product, Integer> {

List<Product> findBySupplierId(
    int supplierId);

Product findByProductName(
    String productName);
}