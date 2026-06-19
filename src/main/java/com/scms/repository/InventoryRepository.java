package com.scms.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.scms.entity.Inventory;

public interface InventoryRepository
        extends JpaRepository<Inventory, Integer> {

}