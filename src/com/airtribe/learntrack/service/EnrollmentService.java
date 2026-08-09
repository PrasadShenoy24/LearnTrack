package com.airtribe.learntrack.service;

import com.airtribe.learntrack.constant.Statuses;
import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.entity.Student;

import java.util.ArrayList;
import java.util.List;

public class EnrollmentService {
    private List<Enrollment> enrollmentList;

    public EnrollmentService(){
        enrollmentList = new ArrayList<>();
    }

    public void addEnrollment(Enrollment enrollment){
        enrollmentList.add(enrollment);
    }

    public List<Enrollment> getEnrollmentList(){
        return enrollmentList;
    }

    public Enrollment findEnrollment(String studentId, String CourseId ){
        for(Enrollment e:enrollmentList){
            if((e.getStudent().getStudentId().equals(studentId)) && (e.getCourse().getCourseId().equals(CourseId))){
                return e;
            }
        }
        return null;
    }

    public boolean updateEnrollment(String studentId, String courseId, Statuses status){
        Enrollment enrollment = findEnrollment(studentId, courseId);

        if (enrollment == null) {
            return false;
        }
        enrollment.setStatus(status);
        return true;
    }
}
