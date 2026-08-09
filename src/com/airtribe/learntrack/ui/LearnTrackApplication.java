package com.airtribe.learntrack.ui;

import com.airtribe.learntrack.constant.Statuses;
import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.service.CourseService;
import com.airtribe.learntrack.service.EnrollmentService;
import com.airtribe.learntrack.service.StudentService;
import com.airtribe.learntrack.util.IdGenerator;

import java.time.LocalDate;
import java.util.InputMismatchException;
import java.util.Scanner;

public class LearnTrackApplication {
    public static void display() {
        System.out.println("=========== LearnTrack ===========");
        System.out.println("        1. Student Management     ");
        System.out.println("        2. Course Management      ");
        System.out.println("        3. Enrollment Management  ");
        System.out.println("        4. Exit                   ");
        System.out.println("==================================");
    }

    // Student Category
    public static void displayStudentMenu() {
        System.out.println("====== Student Management ======");
        System.out.println("1. Add Student");
        System.out.println("2. View All Students");
        System.out.println("3. Find Student");
        System.out.println("4. Update Student");
        System.out.println("5. Deactivate Student");
        System.out.println("6. Back");
        System.out.println("================================");
    }

    private static void addStudent(Scanner scanner, StudentService studentService) {
        System.out.println("Enter Valid Id");
        int id = scanner.nextInt();
        if (studentService.findStudentById(id) != null) {
            System.out.println("Student ID already exists.");
            return;
        }
        System.out.println("Enter your first name:");
        String firstName = scanner.next();
        System.out.println("Enter your last name:");
        String lastName = scanner.next();
        System.out.println("Enter your email:");
        String email = scanner.next();
        String studentID = IdGenerator.getNextStudentId();
        System.out.println("Generated Student ID: " + studentID);
        System.out.println("Enter Batch::");
        String batch = scanner.next();

        Student student = new Student(
                id,
                firstName,
                lastName,
                email,
                studentID,
                batch);

        studentService.addStudent(student);
        System.out.println("Student added successfully.");
    }

    public static void viewStudent(StudentService studentService) {
        if (studentService.getAllStudents().isEmpty()) {
            System.out.println("No students available.");
            return;
        }
        for (Student student : studentService.getAllStudents()) {

            System.out.println(student);

        }
    }

    private static void updateStudent(
            Scanner scanner,
            StudentService studentService) {
        System.out.println("Enter the student Id");
        String id = scanner.next();
        Student student = null;
        try {
            student = studentService.findStudentById(id);
        } catch (EntityNotFoundException e) {
            System.out.println(e.getMessage());
        }
        System.out.println("Enter your first name:");
        String firstName = scanner.next();
        System.out.println("Enter your last name:");
        String lastName = scanner.next();
        System.out.println("Enter your email:");
        String email = scanner.next();
        System.out.println("Enter your batch:");
        String batch = scanner.next();
        studentService.updateStudent(student, firstName, lastName, email, batch);
    }

    public static void findStudent(Scanner scanner, StudentService studentService) {
        System.out.println("Enter your Student ID:");
        String studentID = scanner.next();
        try {
            Student student = studentService.findStudentById(studentID);
            System.out.println(student);

        } catch (EntityNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void removeStudent(Scanner scanner, StudentService studentService) {
        System.out.println("Enter the StudentID whom you want to remove:");
        String studentId = scanner.next();
        studentService.deactivateStudent(studentId);
        System.out.println("Student Deactivated Successfully");

    }

    // Course Category
    public static void displayCourseMenu() {
        System.out.println("====== Course Management ======");
        System.out.println("1. Add Course");
        System.out.println("2. View All Course");
        System.out.println("3. Find Course");
        System.out.println("4. Update Course");
        System.out.println("5. Delete Course");
        System.out.println("6. Back");
        System.out.println("================================");
    }

    public static void addCourse(Scanner scanner, CourseService courseService) {
        System.out.println("Enter the course name:");
        String courseName = scanner.next();
        System.out.println("Enter the description:");
        String description = scanner.next();
        System.out.println("Enter the duration eg:3:");
        int duration = scanner.nextInt();
        System.out.println("Enter the instructor:");
        String instructor = scanner.next();
        System.out.println("Enter the fee:");
        double fee = scanner.nextDouble();
        String courseId = IdGenerator.getNextCourseId();
        System.out.println("Generated course ID: " + courseId);
        try {
            courseService.findCourseById(courseId);
            System.out.println("Course ID already exists.");

        } catch (EntityNotFoundException e) {

            Course course = new Course(
                    courseId,
                    courseName,
                    description,
                    duration,
                    instructor,
                    fee);

            courseService.addCourse(course);
            System.out.println("Course added successfully");
        }
    }

    public static void viewCourse(CourseService courseService) {
        if (courseService.getAllCourses().isEmpty()) {
            System.out.println("No courses available.");
            return;
        }
        for (Course course : courseService.getAllCourses()) {
            System.out.println(course);
        }
    }

    public static void findCourse(Scanner scanner, CourseService courseService) {
        System.out.println("Enter your course ID:");
        String courseID = scanner.next();
        try {
            Course course = courseService.findCourseById(courseID);
            System.out.println(course);

        } catch (EntityNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void updateCourse(Scanner scanner, CourseService courseService) {
        System.out.println("Enter course ID: ");
        String courseId = scanner.next();
        System.out.println("Enter the course name:");
        String courseName = scanner.next();
        System.out.println("Enter the description:");
        String description = scanner.next();
        System.out.println("Enter the duration eg:3:");
        int duration = scanner.nextInt();
        System.out.println("Enter the instructor:");
        String instructor = scanner.next();
        System.out.println("Enter the fee:");
        double fee = scanner.nextDouble();
        if (courseService.updateCourse(courseId, courseName, description, duration, instructor, fee)) {
            System.out.println("Updated Scuccessfully!");
        } else {
            System.out.println("Update Failed");
        }
    }

    public static void removeCourse(Scanner scanner, CourseService courseService) {
        System.out.println("Enter the courseId which you want to remove:");
        String courseId = scanner.next();
        if (courseService.deleteCourse(courseId)) {
            System.out.println("Course Removed Successfully");
        } else {
            System.out.println("Course not exist");
        }
    }

    public static void displayEnrollmentMenu() {
        System.out.println("====== Enrollment Management ======");
        System.out.println("1. Add Enrollment");
        System.out.println("2. View All Enrollment");
        System.out.println("3. Find Enrollment");
        System.out.println("4. Update Enrollment");
        System.out.println("5. Back");
        System.out.println("================================");
    }



    private static void updateEnrollment(Scanner scanner, EnrollmentService enrollmentService) {
        System.out.println("Enter the StudentID whom you want to update:");
        String studentID = scanner.next();
        System.out.println("Enter the CourseId whom you want to update:");
        String courseId = scanner.next();
        System.out.println("Enter 0 to mark cancelled or 1 to mark completed :");
        String status = scanner.next();
        if (enrollmentService.updateEnrollment(studentID, courseId, status.equals('0')? Statuses.CANCELLED: Statuses.COMPLETED)){
            System.out.println("Enrollment Removed Successfully");
        } else {
            System.out.println("Enrollment not exist");
        }
    }

    private static void findEnrollment(Scanner scanner, EnrollmentService enrollmentService) {
        System.out.println("Enter the StudentID:");
        String studentID = scanner.next();
        System.out.println("Enter the CourseId:");
        String courseId = scanner.next();
        Enrollment enrollment = enrollmentService.findEnrollment(studentID, courseId);
        if (enrollment == null) {
            System.out.println("Enrollment not found.");
        } else {
            System.out.println(enrollment);
        }
    }

    private static void viewEnrollment(EnrollmentService enrollmentService) {
        if (enrollmentService.getEnrollmentList().isEmpty()) {
            System.out.println("No enrollments available.");
            return;
        }
        for (Enrollment enrollment : enrollmentService.getEnrollmentList()) {
            System.out.println(enrollment);
        }
    }

    private static void addEnrollment(Scanner scanner, EnrollmentService enrollmentService, StudentService studentService, CourseService courseService) {
        System.out.println("Enter your Student ID:");
        String studentId = scanner.next();
        System.out.println("Enter the course Id:");
        String courseId = scanner.next();
        try {
            Student student = studentService.findStudentById(studentId);
            Course course = courseService.findCourseById(courseId);
            Enrollment existing =
                    enrollmentService.findEnrollment(studentId, courseId);

            if (existing != null) {
                System.out.println("Student is already enrolled.");
                return;
            }


            Enrollment enrollment = new Enrollment(student, course, LocalDate.now(), Statuses.ACTIVE);
            enrollmentService.addEnrollment(enrollment);
            student.addCourse(course);
            System.out.println("Enrolled Successfully");
        } catch (EntityNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }

    private static int readInt(Scanner scanner) {

        while (true) {

            try {
                return scanner.nextInt();
            } catch (InputMismatchException e) {

                System.out.println("Please enter a valid number.");

                scanner.nextLine();
            }
        }
    }


    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        StudentService studentService = new StudentService();
        CourseService courseService = new CourseService();
        EnrollmentService enrollmentService = new EnrollmentService();

        boolean isRunning = true;


        while (isRunning) {
            display();
            System.out.println("Enter your choice :");
            int choice = readInt(scanner);
            switch (choice) {
                case 1:
                    boolean studentMenu = true;
                    while (studentMenu) {
                        displayStudentMenu();
                        int studentChoice = readInt(scanner);
                        switch (studentChoice) {
                            case 1:
                                addStudent(scanner, studentService);
                                break;
                            case 2:
                                viewStudent(studentService);
                                break;
                            case 3:
                                findStudent(scanner, studentService);
                                break;
                            case 4:
                                updateStudent(scanner, studentService);
                                break;
                            case 5:
                                removeStudent(scanner, studentService);
                                break;
                            case 6:
                                studentMenu = false;
                                break;

                            default:
                                System.out.println("Invalid Choice");
                                break;

                        }


                    }
                    break;
                case 2:
                    boolean courseMenu = true;
                    while (courseMenu) {
                        displayCourseMenu();
                        int courseChoice = readInt(scanner);
                        switch (courseChoice) {
                            case 1:
                                addCourse(scanner, courseService);
                                break;
                            case 2:
                                viewCourse(courseService);
                                break;
                            case 3:
                                findCourse(scanner, courseService);
                                break;
                            case 4:
                                updateCourse(scanner, courseService);
                                break;
                            case 5:
                                removeCourse(scanner, courseService);
                                break;
                            case 6:
                                courseMenu = false;
                                break;

                            default:
                                System.out.println("Invalid Choice");
                                break;

                        }
                    }
                    break;
                case 3:
                    boolean enrollmentMenu = true;
                    while (enrollmentMenu) {
                        displayEnrollmentMenu();
                        int courseChoice = readInt(scanner);
                        switch (courseChoice) {
                            case 1:
                                addEnrollment(scanner, enrollmentService, studentService, courseService);
                                break;
                            case 2:
                                viewEnrollment(enrollmentService);
                                break;
                            case 3:
                                findEnrollment(scanner, enrollmentService);
                                break;
                            case 4:
                                updateEnrollment(scanner, enrollmentService);
                                break;
                            case 5:
                                enrollmentMenu = false;
                                break;

                            default:
                                System.out.println("Invalid Choice");
                                break;

                        }
                    }
                    break;
                case 4:
                    isRunning = false;
                    System.out.println("Exited!");
                    break;
                default:
                    System.out.println("Invalid Choice");
                    break;
            }
        }

        scanner.close();
    }


}
