package com.scms.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.scms.entity.Supplier;
import com.scms.entity.User;
import com.scms.repository.SupplierRepository;
import com.scms.repository.UserRepository;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private SupplierRepository supplierRepository;

    public User login(
            String username,
            String password) {

        return userRepository
                .findByUsernameAndPassword(
                        username,
                        password);
    }

    public String registerSupplier(
            String email,
            String password) {

        Supplier supplier =
                supplierRepository.findByEmail(email);

        if (supplier == null) {
            return "Supplier Not Found";
        }

        User existingUser =
                userRepository.findByUsername(email);

        if (existingUser != null) {
            return "Supplier Account Already Exists";
        }

        User user = new User();

        user.setUsername(email);
        user.setPassword(password);
        user.setRole("SUPPLIER");
        user.setSupplierId(
                supplier.getSupplierId());

        userRepository.save(user);

        return "Supplier Registered Successfully";
    }
    public String registerCustomer(
            String username,
            String password) {

        User existingUser =
                userRepository.findByUsername(
                        username);

        if (existingUser != null) {

            return "Customer Already Exists";

        }

        User user = new User();

        user.setUsername(username);
        user.setPassword(password);
        user.setRole("CUSTOMER");

        userRepository.save(user);

        return "Customer Registered Successfully";
    }
}