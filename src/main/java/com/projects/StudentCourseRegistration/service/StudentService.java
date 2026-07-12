package com.projects.StudentCourseRegistration.service;

import com.projects.StudentCourseRegistration.model.Student;
import com.projects.StudentCourseRegistration.repository.StudentRepository;
import com.projects.StudentCourseRegistration.exception.InvalidRequestException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public void addStudent(Student student) {
        if (student.getFirstName() == null || student.getFirstName().trim().isEmpty()) {
            throw new InvalidRequestException("First name cannot be empty");
        }
        if (student.getLastName() == null || student.getLastName().trim().isEmpty()) {
            throw new InvalidRequestException("Last name cannot be empty");
        }
        if (student.getEmail() == null || !student.getEmail().contains("@")) {
            throw new InvalidRequestException("Invalid email address");
        }
        studentRepository.addStudent(student);
    }

    public List<Student> getAllStudents() {
        return studentRepository.getAllStudents();
    }

    public void updateStudent(Student student) {
        if (student.getId() == null) {
            throw new InvalidRequestException("Student ID is required for updates");
        }
        if (student.getFirstName() == null || student.getFirstName().trim().isEmpty()) {
            throw new InvalidRequestException("First name cannot be empty");
        }
        if (student.getLastName() == null || student.getLastName().trim().isEmpty()) {
            throw new InvalidRequestException("Last name cannot be empty");
        }
        if (student.getEmail() == null || !student.getEmail().contains("@")) {
            throw new InvalidRequestException("Invalid email address");
        }
        studentRepository.updateStudent(student);
    }

    public void deleteStudent(Integer id) {
        if (id == null) {
            throw new InvalidRequestException("Student ID cannot be null");
        }
        studentRepository.deleteStudent(id);
    }
}
