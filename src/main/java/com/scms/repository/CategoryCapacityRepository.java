package com.scms.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.scms.entity.CategoryCapacity;

public interface CategoryCapacityRepository
        extends JpaRepository<CategoryCapacity, Integer> {

}