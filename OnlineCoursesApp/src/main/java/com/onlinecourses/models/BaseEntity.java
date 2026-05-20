package com.onlinecourses.models;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * Abstract base class for all entities
 * Demonstrates inheritance and abstraction principles
 */
public abstract class BaseEntity implements Serializable {
    protected int id;
    protected LocalDateTime createdAt;

    public BaseEntity() {
        this.createdAt = LocalDateTime.now();
    }

    public BaseEntity(int id) {
        this.id = id;
        this.createdAt = LocalDateTime.now();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    @Override
    public abstract String toString();
}