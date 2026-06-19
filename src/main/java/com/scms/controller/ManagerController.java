package com.scms.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.scms.entity.Manager;
import com.scms.service.ManagerService;

@RestController
@RequestMapping("/managers")
@CrossOrigin(origins = "http://localhost:5173")
public class ManagerController {

    @Autowired
    private ManagerService managerService;

    @GetMapping
    public List<Manager> getAllManagers() {
        return managerService.getAllManagers();
    }

    @GetMapping("/{id}")
    public Manager getManagerById(
            @PathVariable int id) {

        return managerService.getManagerById(id);
    }

    @PostMapping
    public Manager addManager(
            @RequestBody Manager manager) {

        return managerService.addManager(manager);
    }

    @PutMapping
    public Manager updateManager(
            @RequestBody Manager manager) {

        return managerService.updateManager(manager);
    }

    @DeleteMapping("/{id}")
    public String deleteManager(
            @PathVariable int id) {

        managerService.deleteManager(id);

        return "Manager Deleted Successfully";
    }
}