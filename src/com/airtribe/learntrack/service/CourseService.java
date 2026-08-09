package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.exception.EntityNotFoundException;

import java.util.ArrayList;
import java.util.List;

public class CourseService {
    private List<Course> courses;
    public CourseService(){
        courses = new ArrayList<>();
    }
    public void addCourse(Course course){
        courses.add(course);
    }
    public boolean updateCourse(
            String courseId,
            String courseName,
            String description,
            int duration,
            String instructor,
            double fee){
        try {
            Course course = findCourseById(courseId);
            course.setCourseName(courseName);
            course.setDescription(description);
            course.setFee(fee);
            course.setInstructor(instructor);
            course.setDuration(duration);
            return true;
        }
        catch (EntityNotFoundException e){
            return false;
        }
    }
    public List<Course> getAllCourses(){
        return courses;
    }
    public Course findCourseById(String courseId)
            throws EntityNotFoundException {

        for (Course c : courses) {
            if (c.getCourseId().equals(courseId)) {
                return c;
            }
        }

        throw new EntityNotFoundException("Course not found.");
    }

    public boolean deleteCourse(String courseId){
        return courses.removeIf(course ->course.getCourseId().equals(courseId));
    }
}
