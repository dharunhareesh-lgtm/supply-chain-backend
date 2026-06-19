package com.scms.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.scms.entity.Manager;
import com.scms.repository.ManagerRepository;

@Service
public class ManagerService {

    @Autowired
    private ManagerRepository managerRepository;

    public List<Manager> getAllManagers() {
        return managerRepository.findAll();
    }

    public Manager getManagerById(int id) {
        return managerRepository.findById(id).orElse(null);
    }

    public Manager addManager(Manager manager) {
        return managerRepository.save(manager);
    }

    public Manager updateManager(Manager manager) {
        return managerRepository.save(manager);
    }

    public void deleteManager(int id) {
        managerRepository.deleteById(id);
    }
}