#  LearnTrack - Student & Course Management System

LearnTrack is a console-based Student & Course Management System developed using Core Java. It allows users to manage students, courses, and enrollments through a menu-driven interface.

This project was built to practice Core Java fundamentals including Object-Oriented Programming, Collections, Exception Handling, and clean code organization.

---

##  Features

### Student Management
- Add Student
- View All Students
- Find Student by ID
- Update Student Details
- Deactivate Student

### Course Management
- Add Course
- View All Courses
- Find Course by ID
- Update Course Details
- Delete Course

### Enrollment Management
- Enroll Student in a Course
- View All Enrollments
- Find Enrollment
- Update Enrollment


##  Project Structure

```
src
└── main
    └── java
        └── com.airtribe.learntrack
            ├── constant
            │   └── Statuses.java
            │
            ├── entity
            │   ├── Person.java
            │   ├── Student.java
            │   ├── Course.java
            │   └── Enrollment.java
            │
            ├── exception
            │   └── EntityNotFoundException.java
            │
            ├── service
            │   ├── StudentService.java
            │   ├── CourseService.java
            │   └── EnrollmentService.java
            │
            ├── ui
            │   └── LearnTrackApplication.java
            │
            └── util
                └── IdGenerator.java
```

---

##  OOP Concepts Implemented

- Encapsulation
- Inheritance
- Method Overriding
- Constructor Overloading
- Constructor Chaining
- Static Members
- Collections using ArrayList
- Exception Handling

---

##  Class Diagram

```
                    Person
         ----------------------------
         - id
         - firstName
         - lastName
         - email
         ----------------------------
                 ▲
                 │
             extends
                 │
              Student
         ----------------------------
         - studentId
         - batch
         - active
         ----------------------------

Student 1 -------- * Enrollment * -------- 1 Course
                         |
                         |
                enrollmentDate
                status
```

---

## ▶️ How to Run

1. Clone the repository

```bash
git clone https://github.com/PrasadShenoy24/LearnTrack.git
```

2. Open the project in IntelliJ IDEA.

3. Make sure JDK 17 (or your installed JDK) is configured.

4. Run:

```
LearnTrackApplication.java
```

---

##  Sample Menu

```
=========== LearnTrack ===========
1. Student Management
2. Course Management
3. Enrollment Management
4. Exit
==================================
```

---

##  Concepts Learned

During this project, I learned:

- Core Java Fundamentals
- Object-Oriented Programming
- Package Organization
- Service Layer Design
- Menu Driven Console Applications
- CRUD Operations
- Collections using ArrayList
- Static Utility Classes
- Exception Handling
- Git and GitHub Workflow

---

##  Author

**Prasad Devadas Shenoy**

GitHub:
https://github.com/PrasadShenoy24