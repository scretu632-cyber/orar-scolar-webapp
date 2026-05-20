package com.onlinecourses.models;

/**
 * Course entity
 * Demonstrates inheritance from BaseEntity
 */
public class Course extends BaseEntity {
    private String title;
    private String description;
    private int teacherId;
    private String category;
    private String level;
    private double price;
    private int durationHours;
    private int maxStudents;

    public Course() {
        super();
    }

    public Course(int id, String title, String description, int teacherId, 
                  String category, String level, double price, int durationHours, int maxStudents) {
        super(id);
        this.title = title;
        this.description = description;
        this.teacherId = teacherId;
        this.category = category;
        this.level = level;
        this.price = price;
        this.durationHours = durationHours;
        this.maxStudents = maxStudents;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Course title cannot be empty");
        }
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        if (description == null || description.trim().isEmpty()) {
            throw new IllegalArgumentException("Description cannot be empty");
        }
        this.description = description;
    }

    public int getTeacherId() {
        return teacherId;
    }

    public void setTeacherId(int teacherId) {
        if (teacherId <= 0) {
            throw new IllegalArgumentException("Invalid teacher ID");
        }
        this.teacherId = teacherId;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        if (category == null || category.trim().isEmpty()) {
            throw new IllegalArgumentException("Category cannot be empty");
        }
        this.category = category;
    }

    public String getLevel() {
        return level;
    }

    public void setLevel(String level) {
        if (level == null || level.trim().isEmpty()) {
            throw new IllegalArgumentException("Level cannot be empty");
        }
        this.level = level;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (price < 0) {
            throw new IllegalArgumentException("Price cannot be negative");
        }
        this.price = price;
    }

    public int getDurationHours() {
        return durationHours;
    }

    public void setDurationHours(int durationHours) {
        if (durationHours <= 0) {
            throw new IllegalArgumentException("Duration must be positive");
        }
        this.durationHours = durationHours;
    }

    public int getMaxStudents() {
        return maxStudents;
    }

    public void setMaxStudents(int maxStudents) {
        if (maxStudents <= 0) {
            throw new IllegalArgumentException("Max students must be positive");
        }
        this.maxStudents = maxStudents;
    }

    @Override
    public String toString() {
        return "Course{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", category='" + category + '\'' +
                ", level='" + level + '\'' +
                ", price=" + price +
                ", durationHours=" + durationHours +
                '}';
    }
}