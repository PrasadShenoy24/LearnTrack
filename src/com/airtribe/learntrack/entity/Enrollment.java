package com.airtribe.learntrack.entity;

import com.airtribe.learntrack.constant.Statuses;

import java.time.LocalDate;

public class Enrollment {

    private Student student;
    private Course course;
    private LocalDate enrollmentDate;
    private Statuses status;

    @Override
    public String toString() {
        return "Enrollment{" +
                "student=" + student +
                ", course=" + course +
                ", enrollmentDate=" + enrollmentDate +
                ", status='" + status + '\'' +
                '}';
    }
    public Enrollment(Student student, Course course, LocalDate enrollmentDate, Statuses status) {
        this.student = student;
        this.course = course;
        this.enrollmentDate = enrollmentDate;
        this.status = status;
    }
    public Student getStudent() {
        return student;
    }
    public Course getCourse() {
        return course;
    }
    public void setStatus(Statuses status){
        this.status = status;
    }
}
