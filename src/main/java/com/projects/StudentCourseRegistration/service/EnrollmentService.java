package com.projects.StudentCourseRegistration.service;

import com.projects.StudentCourseRegistration.model.Enrollment;
import com.projects.StudentCourseRegistration.model.EnrollmentDetails;
import com.projects.StudentCourseRegistration.model.EnrollmentCourse;
import com.projects.StudentCourseRegistration.repository.EnrollmentRepository;
import com.projects.StudentCourseRegistration.exception.InvalidRequestException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class EnrollmentService {

    private final EnrollmentRepository enrollmentRepository;

    public EnrollmentService(EnrollmentRepository enrollmentRepository) {
        this.enrollmentRepository = enrollmentRepository;
    }

    @Transactional
    public void addEnrollment(Enrollment enrollment) {
        if (enrollment.getStudentId() == null) {
            throw new InvalidRequestException("Student ID cannot be null");
        }
        if (enrollment.getCourseId() == null) {
            throw new InvalidRequestException("Course ID cannot be null");
        }
        enrollmentRepository.addEnrollment(enrollment);
    }

    public List<EnrollmentDetails> getAllEnrollments() {
        return enrollmentRepository.getAllEnrollmentDetails();
    }

    public List<String> getCoursesForStudent(Integer studentId) {
        if (studentId == null) {
            throw new InvalidRequestException("Student ID cannot be null");
        }
        return enrollmentRepository.getCoursesForStudent(studentId);
    }

    public void deleteEnrollment(Integer id) {
        if (id == null) {
            throw new InvalidRequestException("Enrollment ID cannot be null");
        }
        enrollmentRepository.deleteEnrollment(id);
    }

    public List<EnrollmentCourse> getStudentEnrollments(Integer studentId) {
        if (studentId == null) {
            throw new InvalidRequestException("Student ID cannot be null");
        }
        return enrollmentRepository.getStudentEnrollments(studentId);
    }
}
