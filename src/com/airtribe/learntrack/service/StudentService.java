package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;

import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.List;

public class StudentService {
    private List<Student> students;

    public StudentService() {
        students = new ArrayList<>();
    }

    public void addStudent(Student student) {
        students.add(student);
    }

    public List<Student> getAllStudents() {
        return students;
    }

    public Student findStudentById(int id) {

        for (Student s : students) {
            if (s.getId() == id) {
                return s;
            }
        }
        return null;
    }

    public Student findStudentById(String StudentId) throws EntityNotFoundException {

        for (Student s : students) {
            if (s.getStudentId().equals(StudentId)) {
                return s;
            }
        }
        throw new EntityNotFoundException("Student Not found.");
    }

    public void updateStudent(
            Student student,
            String firstName,
            String lastName,
            String email,
            String batch) {
        try {
            student.setFirstName(firstName);
            student.setLastName(lastName);
            student.setEmail(email);
            student.setBatch(batch);
            System.out.println("Updated Successfully");
        }
        catch (Exception e){
            System.out.println("Update Failed");
        }
    }

    public void deactivateStudent(String studentId) {
        try {
            Student student = findStudentById(studentId);
            if (student.isActive()) {
                student.setActive(false);
                System.out.println("Student Deactivated successfully");
            }
            System.out.println("Student does not exist.");
        } catch (EntityNotFoundException e) {
            System.out.println("Student does not exist.");

        }

    }
}
