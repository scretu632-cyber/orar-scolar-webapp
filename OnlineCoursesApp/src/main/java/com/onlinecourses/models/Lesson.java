package com.onlinecourses.models;

/**
 * Lesson entity
 * Demonstrates inheritance and encapsulation
 */
public class Lesson extends BaseEntity {
    private int courseId;
    private String title;
    private String description;
    private int lessonOrder;
    private int durationMinutes;
    private String videoUrl;
    private String resources;

    public Lesson() {
        super();
    }

    public Lesson(int id, int courseId, String title, String description,
                  int lessonOrder, int durationMinutes, String videoUrl, String resources) {
        super(id);
        this.courseId = courseId;
        this.title = title;
        this.description = description;
        this.lessonOrder = lessonOrder;
        this.durationMinutes = durationMinutes;
        this.videoUrl = videoUrl;
        this.resources = resources;
    }

    public int getCourseId() {
        return courseId;
    }

    public void setCourseId(int courseId) {
        if (courseId <= 0) {
            throw new IllegalArgumentException("Invalid course ID");
        }
        this.courseId = courseId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Lesson title cannot be empty");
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

    public int getLessonOrder() {
        return lessonOrder;
    }

    public void setLessonOrder(int lessonOrder) {
        if (lessonOrder <= 0) {
            throw new IllegalArgumentException("Lesson order must be positive");
        }
        this.lessonOrder = lessonOrder;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        if (durationMinutes <= 0) {
            throw new IllegalArgumentException("Duration must be positive");
        }
        this.durationMinutes = durationMinutes;
    }

    public String getVideoUrl() {
        return videoUrl;
    }

    public void setVideoUrl(String videoUrl) {
        this.videoUrl = videoUrl;
    }

    public String getResources() {
        return resources;
    }

    public void setResources(String resources) {
        this.resources = resources;
    }

    @Override
    public String toString() {
        return "Lesson{" +
                "id=" + id +
                ", courseId=" + courseId +
                ", title='" + title + '\'' +
                ", lessonOrder=" + lessonOrder +
                ", durationMinutes=" + durationMinutes +
                '}';
    }
}