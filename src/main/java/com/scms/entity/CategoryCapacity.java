package com.scms.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "category_capacity")
public class CategoryCapacity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int capacityId;

    private String category;

    private int maxCapacity;

    private int usedCapacity;

    public CategoryCapacity() {
    }

    public int getCapacityId() {
        return capacityId;
    }

    public void setCapacityId(int capacityId) {
        this.capacityId = capacityId;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public int getMaxCapacity() {
        return maxCapacity;
    }

    public void setMaxCapacity(int maxCapacity) {
        this.maxCapacity = maxCapacity;
    }

    public int getUsedCapacity() {
        return usedCapacity;
    }

    public void setUsedCapacity(int usedCapacity) {
        this.usedCapacity = usedCapacity;
    }
}