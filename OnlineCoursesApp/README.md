# Online Courses Management System

## Overview
A comprehensive JavaFX desktop application for managing online courses, including teachers, courses, lessons, students, and enrollments.

## Features

### 1. Database Management
- SQLite database with 5 related tables:
  - **Teachers**: Store instructor information
  - **Courses**: Manage course details and pricing
  - **Lessons**: Track lesson content and resources
  - **Students**: Manage student registrations
  - **Enrollments**: Track student course enrollments and progress

### 2. CRUD Operations
- ✅ **Create**: Add new records to all entities
- ✅ **Read**: Display all data in organized tables
- ✅ **Update**: Edit existing records
- ✅ **Delete**: Remove records with confirmation dialogs

### 3. Search & Filtering
- Search teachers by name, email, or specialization
- Search courses by title, category, or description
- Filter courses by level (Beginner, Intermediate, Advanced, Expert)
- Search lessons by title
- Filter enrollments by status

### 4. Reports (Minimum 3)
1. **Revenue Report**: Total revenue from all courses
2. **Course Report**: Courses with teacher names and enrollment counts
3. **Student Progress Report**: Student performance and completion status
4. **Teacher Statistics**: Teachers and their course counts

### 5. Export Functionality
- Export data to CSV format
- Export reports to TXT and CSV
- Formatted and readable output

### 6. Object-Oriented Programming
- **Classes**: BaseEntity, Teacher, Course, Lesson, Student, Enrollment
- **Inheritance**: All entities extend BaseEntity
- **Polymorphism**: Generic Repository<T> interface
- **Interfaces**: Repository pattern for data access
- **Enums**: CourseLevel, EnrollmentStatus
- **Collections**: ArrayList, ObservableList for data management

### 7. Exception Handling
- Try-catch blocks for database operations
- Validation error messages
- User-friendly error dialogs

### 8. Data Validation
- ✓ Non-empty field validation
- ✓ Email format validation
- ✓ Positive number validation
- ✓ Price and duration checks
- ✓ Date validation

## Project Structure
```
OnlineCoursesApp/
├── pom.xml
├── src/
│   └── main/
│       └── java/
│           └── com/onlinecourses/
│               ├── Main.java
│               ├── database/
│               │   └── DatabaseConnection.java
│               ├── models/
│               │   ├── BaseEntity.java
│               │   ├── Teacher.java
│               │   ├── Course.java
│               │   ├── Lesson.java
│               │   ├── Student.java
│               │   ├── Enrollment.java
│               │   ├── CourseLevel.java
│               │   └── EnrollmentStatus.java
│               ├── repository/
│               │   ├── Repository.java
│               │   ├── TeacherRepository.java
│               │   ├── CourseRepository.java
│               │   ├── LessonRepository.java
│               │   ├── StudentRepository.java
│               │   └── EnrollmentRepository.java
│               └── ui/
│                   ├── MainWindow.java
│                   └── controllers/
│                       ├── TeacherController.java
│                       ├── CourseController.java
│                       ├── LessonController.java
│                       ├── StudentController.java
│                       ├── EnrollmentController.java
│                       └── ReportsController.java
```

## Installation & Setup

### Requirements
- Java 11 or higher
- Maven 3.6+
- SQLite (included via JDBC)

### Steps
1. Clone the repository
2. Navigate to OnlineCoursesApp directory
3. Run: `mvn clean install`
4. Run: `mvn javafx:run`

## Usage

### Main Tabs
1. **Teachers**: Manage instructor information
2. **Courses**: Create and manage online courses
3. **Lessons**: Add lessons to courses with resources
4. **Students**: Register and manage students
5. **Enrollments**: Track student course enrollments
6. **Reports**: View and export various reports

### Adding Records
1. Click "Add" button in any section
2. Fill in required fields (marked with asterisks)
3. Click "OK" to save
4. Success message will appear

### Editing Records
1. Select a record from the table
2. Click "Edit" button
3. Modify the fields
4. Click "OK" to save changes

### Deleting Records
1. Select a record from the table
2. Click "Delete" button
3. Confirm deletion in the dialog
4. Record will be removed

### Searching
1. Enter search term in the search box
2. Click "Search" button
3. Results will be filtered in the table
4. Click "Reset" to show all records

### Generating Reports
1. Go to "Reports" tab
2. Select desired report type
3. View report in the interface
4. Click "Export" to save as CSV or TXT

## Database Schema

### Teachers Table
```sql
CREATE TABLE teachers (
  id INTEGER PRIMARY KEY,
  name TEXT NOT NULL,
  email TEXT NOT NULL UNIQUE,
  phone TEXT NOT NULL,
  specialization TEXT NOT NULL,
  experience_years INTEGER NOT NULL,
  created_at TIMESTAMP
)
```

### Courses Table
```sql
CREATE TABLE courses (
  id INTEGER PRIMARY KEY,
  title TEXT NOT NULL,
  description TEXT NOT NULL,
  teacher_id INTEGER NOT NULL,
  category TEXT NOT NULL,
  level TEXT NOT NULL,
  price REAL NOT NULL,
  duration_hours INTEGER NOT NULL,
  max_students INTEGER NOT NULL,
  created_at TIMESTAMP,
  FOREIGN KEY(teacher_id) REFERENCES teachers(id)
)
```

### Lessons Table
```sql
CREATE TABLE lessons (
  id INTEGER PRIMARY KEY,
  course_id INTEGER NOT NULL,
  title TEXT NOT NULL,
  description TEXT NOT NULL,
  lesson_order INTEGER NOT NULL,
  duration_minutes INTEGER NOT NULL,
  video_url TEXT,
  resources TEXT,
  created_at TIMESTAMP,
  FOREIGN KEY(course_id) REFERENCES courses(id)
)
```

### Students Table
```sql
CREATE TABLE students (
  id INTEGER PRIMARY KEY,
  name TEXT NOT NULL,
  email TEXT NOT NULL UNIQUE,
  phone TEXT NOT NULL,
  registration_date TIMESTAMP
)
```

### Enrollments Table
```sql
CREATE TABLE enrollments (
  id INTEGER PRIMARY KEY,
  student_id INTEGER NOT NULL,
  course_id INTEGER NOT NULL,
  enrollment_date TIMESTAMP,
  completion_status TEXT NOT NULL,
  progress_percentage INTEGER,
  UNIQUE(student_id, course_id),
  FOREIGN KEY(student_id) REFERENCES students(id),
  FOREIGN KEY(course_id) REFERENCES courses(id)
)
```

## OOP Principles Demonstrated

### Inheritance
```java
public class Teacher extends BaseEntity { ... }
public class Course extends BaseEntity { ... }
```

### Polymorphism
```java
public interface Repository<T> { ... }
public class TeacherRepository implements Repository<Teacher> { ... }
public class CourseRepository implements Repository<Course> { ... }
```

### Encapsulation
- Private fields with public getters/setters
- Data validation in setter methods

### Collections
- ArrayList for storing multiple entities
- ObservableList for JavaFX table binding

### Enums
```java
public enum CourseLevel { BEGINNER, INTERMEDIATE, ADVANCED, EXPERT }
public enum EnrollmentStatus { ENROLLED, IN_PROGRESS, COMPLETED, WITHDRAWN }
```

## Error Handling

The application includes comprehensive error handling:
- Database connection errors
- Validation errors with user-friendly messages
- File export errors
- Duplicate entry prevention

## Testing

Run unit tests with:
```bash
mvn test
```

## Future Enhancements
- User authentication
- Email notifications
- Advanced analytics
- PDF report generation
- Course recommendations

## License
MIT License

## Author
Online Courses Development Team
