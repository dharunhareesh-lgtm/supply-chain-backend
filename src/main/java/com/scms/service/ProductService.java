package com.scms.service;
import com.scms.entity.Inventory;
import com.scms.repository.InventoryRepository;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.scms.entity.Product;
import com.scms.repository.ProductRepository;
@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private InventoryRepository inventoryRepository;

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public Product getProductById(int id) {
        return productRepository.findById(id).orElse(null);
    }

    public Product addProduct(Product product) {

        product.setStatus("PENDING");

        return productRepository.save(product);
    }

    // <-- REPLACE THIS METHOD
    public Product updateProduct(Product product) {

        Product existingProduct =
                productRepository
                .findById(
                    product.getProductId()
                )
                .orElse(null);

        if (existingProduct != null &&
            !"APPROVED".equals(
                existingProduct.getStatus()
            ) &&
            "APPROVED".equals(
                product.getStatus()
            )) {

            Inventory inventory =
                    new Inventory();

            inventory.setProductName(
                    product.getProductName());

            inventory.setQuantity(
                    product.getStock());

            inventory.setWarehouseLocation(
                    product.getCategory());

            inventoryRepository.save(
                    inventory);
        }

        return productRepository.save(
                product);
    }

    public void deleteProduct(int id) {
        productRepository.deleteById(id);
    }

    public List<Product> getProductsBySupplierId(int supplierId) {
        return productRepository.findBySupplierId(supplierId);
    }
}