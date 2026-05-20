package com.onlinecourses.database;

import java.sql.*;
import java.io.File;

public class DatabaseConnection {
    private static DatabaseConnection instance;
    private Connection connection;
    private static final String DB_URL = "jdbc:sqlite:onlinecourses.db";

    private DatabaseConnection() {}

    public static synchronized DatabaseConnection getInstance() {
        if (instance == null) {
            instance = new DatabaseConnection();
        }
        return instance;
    }

    public Connection getConnection() throws SQLException {
        if (connection == null || connection.isClosed()) {
            connection = DriverManager.getConnection(DB_URL);
        }
        return connection;
    }

    public void initializeDatabase() {
        try (Connection conn = getConnection(); Statement stmt = conn.createStatement()) {
            // Create tables
            createTeachersTable(stmt);
            createCoursesTable(stmt);
            createLessonsTable(stmt);
            createStudentsTable(stmt);
            createEnrollmentsTable(stmt);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void createTeachersTable(Statement stmt) throws SQLException {
        String sql = "CREATE TABLE IF NOT EXISTS teachers (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "name TEXT NOT NULL," +
                "email TEXT NOT NULL UNIQUE," +
                "phone TEXT NOT NULL," +
                "specialization TEXT NOT NULL," +
                "experience_years INTEGER NOT NULL," +
                "created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP)";
        stmt.execute(sql);
    }

    private void createCoursesTable(Statement stmt) throws SQLException {
        String sql = "CREATE TABLE IF NOT EXISTS courses (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "title TEXT NOT NULL," +
                "description TEXT NOT NULL," +
                "teacher_id INTEGER NOT NULL," +
                "category TEXT NOT NULL," +
                "level TEXT NOT NULL," +
                "price REAL NOT NULL," +
                "duration_hours INTEGER NOT NULL," +
                "max_students INTEGER NOT NULL," +
                "created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP," +
                "FOREIGN KEY(teacher_id) REFERENCES teachers(id))";
        stmt.execute(sql);
    }

    private void createLessonsTable(Statement stmt) throws SQLException {
        String sql = "CREATE TABLE IF NOT EXISTS lessons (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "course_id INTEGER NOT NULL," +
                "title TEXT NOT NULL," +
                "description TEXT NOT NULL," +
                "lesson_order INTEGER NOT NULL," +
                "duration_minutes INTEGER NOT NULL," +
                "video_url TEXT," +
                "resources TEXT," +
                "created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP," +
                "FOREIGN KEY(course_id) REFERENCES courses(id))";
        stmt.execute(sql);
    }

    private void createStudentsTable(Statement stmt) throws SQLException {
        String sql = "CREATE TABLE IF NOT EXISTS students (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "name TEXT NOT NULL," +
                "email TEXT NOT NULL UNIQUE," +
                "phone TEXT NOT NULL," +
                "registration_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP)";
        stmt.execute(sql);
    }

    private void createEnrollmentsTable(Statement stmt) throws SQLException {
        String sql = "CREATE TABLE IF NOT EXISTS enrollments (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "student_id INTEGER NOT NULL," +
                "course_id INTEGER NOT NULL," +
                "enrollment_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP," +
                "completion_status TEXT NOT NULL," +
                "progress_percentage INTEGER DEFAULT 0," +
                "UNIQUE(student_id, course_id)," +
                "FOREIGN KEY(student_id) REFERENCES students(id)," +
                "FOREIGN KEY(course_id) REFERENCES courses(id))";
        stmt.execute(sql);
    }

    public void close() throws SQLException {
        if (connection != null && !connection.isClosed()) {
            connection.close();
        }
    }
}