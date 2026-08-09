# LearnTrack: Architecture & Design Overview

## Project Summary

This document outlines the architectural decisions and structural design of LearnTrack, a command-line-based application for managing courses and students. Built with Core Java, the system heavily relies on Object-Oriented Programming (OOP) paradigms and utilizes a tiered architecture to ensure the codebase remains clean, modular, and ready for future scaling.

---

## Utilizing `ArrayList` Over Fixed Arrays

To store records for Students, Courses, and Enrollments, the collection framework (`ArrayList`) was chosen over standard arrays.

### Key Advantages

*   **Fluid Resizing:** Unlike fixed-size arrays, an `ArrayList` automatically grows or shrinks based on the data volume.
*   **Reduced Boilerplate:** It eliminates the need to manually write logic for array expansion.
*   **Built-in Utility:** Standard operations are handled effortlessly through native methods like `add()`, `remove()`, `contains()`, and `size()`.
*   **Simplified CRUD:** Database-style operations are much easier to implement and maintain.

**Code Example:**
```java
List<Student> studentRoster = new ArrayList<>();
```

---

## Implementation of Static Methods

A dedicated utility class, `IdGenerator`, was created to handle the assignment of unique identifiers across the system.

```java
public class IdGenerator {
    public static String getNextStudentId() { }
}
```

### Rationale

*   **Centralized Generation:** It provides a single source of truth for creating IDs for courses, students, and enrollments.
*   **Global State:** Static elements belong to the class itself, allowing the application to share a single, unified counter.
*   **Efficiency:** Developers can fetch a new ID without needing to instantiate an object first.

**Code Example:**
```java
String newStudentId = IdGenerator.getNextStudentId();
```

---

## Application of Inheritance

To promote reusability and adhere to the DRY (Don't Repeat Yourself) principle, a parent-child class hierarchy was established:

**Hierarchy Structure:**
`Person` (Parent Class) -> `Student` (Child Class)

The **Person** base class manages universal attributes:
*   id
*   firstName
*   lastName
*   email

The **Student** subclass inherits those traits and introduces specific fields:
*   studentId
*   batch
*   active

### Benefits

*   Dramatically reduces redundant variable declarations.
*   Encourages clean code reuse.
*   Simplifies future updates to user properties.

---

## Leveraging Constructor Overloading

The `Student` entity features multiple constructors to handle different data initialization scenarios.

**Code Example:**
```java
Student(int id, String firstName, String lastName, 
        String email, String studentId, String batch);

Student(int id, String firstName, String lastName, String email, String studentId, String batch, enrolledCourses);

```

This ensures maximum flexibility, allowing object instantiation even when certain optional data points (like an email address) are missing at the time of creation.

---

## Constructor Chaining via `this()`

To prevent repeating setup logic across the overloaded constructors, the `this()` keyword is used to forward calls from one constructor to another.

### Benefits

*   Centralizes property assignment rules.
*   Keeps class structures clean and readable.

---

## Utilizing Method Overriding

Custom implementations of inherited methods were provided in the child classes to handle specialized formatting.

**Overridden Methods:**
*   `toString()`

### Benefits

*   Demonstrates runtime polymorphism.
*   Allows the `Student` class to output its data uniquely while honoring the standard method signatures dictated by the `Person` class.

---

## Data Hiding with Encapsulation

Security and data integrity are enforced by ensuring all entity properties are marked as `private`. Interaction with this data is strictly controlled through public getter and setter methods.

### Benefits

*   Guards the internal state of objects against unintended external modifications.
*   Ensures validation logic can be added later without breaking existing code.
*   Promotes long-term stability and security.

---

## Tiered Application Architecture

The codebase is logically divided into three distinct layers to properly separate concerns.

**Workflow Hierarchy:**
User Interface -> Business Logic (Service) -> Data Models (Entity)

### Entity Layer
Acts as the blueprint for the application data, containing classes like Person, Student, Course, and Enrollment.

### Service Layer
Houses the core operational logic and data manipulation rules (e.g., StudentService, CourseService).

### UI Layer
Manages the user experience by rendering console menus, capturing user inputs, and printing output from the services.

Dividing responsibilities in this manner makes navigating, testing, and debugging the project significantly easier.

---

## Robust Exception Handling

To ensure the application doesn't abruptly crash due to bad inputs or missing data, standard `try-catch` blocks were implemented throughout the execution flow.

**Examples of Handled Exceptions:**
*   `EntityNotFoundException` (a custom exception for missing database records)

This approach ensures a smooth user experience by providing actionable, plain-text error feedback instead of raw stack traces.

---

## Final Thoughts

This system serves as a comprehensive showcase of foundational Java capabilities. It successfully integrates core Object-Oriented principles, dynamic collections, layered architectural design, and graceful error handling.
