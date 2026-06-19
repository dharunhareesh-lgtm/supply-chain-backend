package com.scms.controller;
import com.scms.dto.RegisterCustomerRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.scms.dto.LoginRequest;
import com.scms.dto.RegisterSupplierRequest;
import com.scms.entity.User;
import com.scms.service.UserService;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/login")
    public User login(
            @RequestBody LoginRequest request) {

        return userService.login(
                request.getUsername(),
                request.getPassword());
    }

    @PostMapping("/register-supplier")
    public String registerSupplier(
            @RequestBody RegisterSupplierRequest request) {

        return userService.registerSupplier(
                request.getEmail(),
                request.getPassword());
    }
    
    @PostMapping("/register-customer")
    public String registerCustomer(
            @RequestBody
            RegisterCustomerRequest request) {

        return userService.registerCustomer(
                request.getUsername(),
                request.getPassword());
    }
}