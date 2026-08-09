package com.airtribe.learntrack.entity;

import java.util.List;

public class Student extends Person {

    private String studentId;
    private String batch;
    private boolean active;
    public boolean isActive() {
        return active;
    }
    public void setActive(boolean active) {
        this.active = active;
    }
    public void setBatch(String batch) {
        this.batch = batch;
    }
    private List<Course> enrolledCourses;
    public Student(int id, String firstName, String lastName, String email, String studentId, String batch) {
        super(id, firstName, lastName, email);
        this.studentId = studentId;
        this.active = true;
        this.batch = batch;

    }

    public Student(int id, String firstName, String lastName, String email, String studentId, String batch, List<Course> enrolledCourses) {
        this(id, firstName, lastName, email, studentId, batch);
        this.enrolledCourses = enrolledCourses;

    }

    @Override
    public String toString() {
        return super.getDisplayName() + "Student{" +
                "studentId='" + this.studentId + '\'' +
                ", batch='" + this.batch + '\'' +
                ", active=" + this.active +
                ", enrolledCourses=" + this.enrolledCourses +
                '}';
    }

    @Override
    public String getDisplayName() {
        return super.getDisplayName() + " (" + studentId + ")";
    }
    public String getStudentId() {
        return studentId;
    }
    public void addCourse(Course course) {
        this.enrolledCourses.add(course);
    }
}
