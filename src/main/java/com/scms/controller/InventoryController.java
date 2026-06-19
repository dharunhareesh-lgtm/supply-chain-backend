package com.scms.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.scms.entity.Inventory;
import com.scms.service.InventoryService;

@RestController
@RequestMapping("/inventory")
@CrossOrigin(origins = "http://localhost:5173")
public class InventoryController {

    @Autowired
    private InventoryService inventoryService;

    @GetMapping
    public List<Inventory> getAllInventory() {
        return inventoryService.getAllInventory();
    }

    @GetMapping("/{id}")
    public Inventory getInventoryById(@PathVariable int id) {
        return inventoryService.getInventoryById(id);
    }

    @PostMapping
    public Inventory addInventory(
            @RequestBody Inventory inventory) {

        return inventoryService.addInventory(inventory);
    }

    @PutMapping
    public Inventory updateInventory(
            @RequestBody Inventory inventory) {

        return inventoryService.updateInventory(inventory);
    }

    @DeleteMapping("/{id}")
    public String deleteInventory(
            @PathVariable int id) {

        inventoryService.deleteInventory(id);

        return "Inventory Deleted Successfully";
    }
}