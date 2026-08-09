package com.airtribe.learntrack.entity;

public class Course {

    private String courseId;
    private String courseName;
    private String description;
    private int duration;
    private String instructor;
    private double fee;

    @Override
    public String toString() {
        return "Course{" + "courseId='" + this.courseId + '\'' + ", courseName='" + this.courseName + '\'' + ", description='" + this.description + '\'' + ", duration=" + this.duration + ", instructor='" + this.instructor + '\'' + ", fee=" + this.fee + '}';
    }

    public Course(String courseId, String courseName, String description, int duration, String instructor, double fee) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.description = description;
        this.duration = duration;
        this.instructor = instructor;
        this.fee = fee;
    }


    public String getCourseId() {
        return courseId;
    }
    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }
    public void setDescription(String description) {
        this.description = description;
    }
    public void setDuration(int duration) {
        this.duration = duration;
    }
    public void setInstructor(String instructor) {
        this.instructor = instructor;
    }
    public void setFee(double fee) {
        this.fee = fee;
    }

}
