package com.scms.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.scms.entity.CategoryCapacity;
import com.scms.repository.CategoryCapacityRepository;

@Service
public class CategoryCapacityService {

    @Autowired
    private CategoryCapacityRepository categoryCapacityRepository;

    public List<CategoryCapacity> getAllCapacities() {
        return categoryCapacityRepository.findAll();
    }

    public CategoryCapacity getCapacityById(int id) {
        return categoryCapacityRepository
                .findById(id)
                .orElse(null);
    }

    public CategoryCapacity addCapacity(
            CategoryCapacity capacity) {

        return categoryCapacityRepository
                .save(capacity);
    }

    public CategoryCapacity updateCapacity(
            CategoryCapacity capacity) {

        return categoryCapacityRepository
                .save(capacity);
    }

    public void deleteCapacity(int id) {

        categoryCapacityRepository
                .deleteById(id);
    }
}