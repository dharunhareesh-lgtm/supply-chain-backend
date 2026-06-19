package com.scms.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.scms.entity.CategoryCapacity;
import com.scms.service.CategoryCapacityService;

@RestController
@RequestMapping("/category-capacity")
@CrossOrigin(origins = "http://localhost:5173")
public class CategoryCapacityController {

    @Autowired
    private CategoryCapacityService categoryCapacityService;

    @GetMapping
    public List<CategoryCapacity> getAllCapacities() {

        return categoryCapacityService
                .getAllCapacities();
    }

    @GetMapping("/{id}")
    public CategoryCapacity getCapacityById(
            @PathVariable int id) {

        return categoryCapacityService
                .getCapacityById(id);
    }

    @PostMapping
    public CategoryCapacity addCapacity(
            @RequestBody CategoryCapacity capacity) {

        return categoryCapacityService
                .addCapacity(capacity);
    }

    @PutMapping
    public CategoryCapacity updateCapacity(
            @RequestBody CategoryCapacity capacity) {

        return categoryCapacityService
                .updateCapacity(capacity);
    }

    @DeleteMapping("/{id}")
    public String deleteCapacity(
            @PathVariable int id) {

        categoryCapacityService
                .deleteCapacity(id);

        return "Category Capacity Deleted Successfully";
    }
}