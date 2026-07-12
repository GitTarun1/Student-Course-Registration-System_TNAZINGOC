package com.projects.StudentCourseRegistration.controller;

import com.projects.StudentCourseRegistration.model.Enrollment;
import com.projects.StudentCourseRegistration.service.EnrollmentService;
import org.springframework.web.bind.annotation.*;
import com.projects.StudentCourseRegistration.model.EnrollmentDetails;
import com.projects.StudentCourseRegistration.model.EnrollmentCourse;

import java.util.List;

@RestController
@RequestMapping("/enrollments")
@CrossOrigin("*")
public class EnrollmentController {

    private final EnrollmentService enrollmentService;

    public EnrollmentController(EnrollmentService enrollmentService) {
        this.enrollmentService = enrollmentService;
    }

    // CREATE
    @PostMapping
    public String addEnrollment(@RequestBody Enrollment enrollment) {
        try {
            enrollmentService.addEnrollment(enrollment);
            return "Enrollment added successfully";
        } catch (RuntimeException e) {
            return e.getMessage();
        }
    }

    // READ
    @GetMapping
    public List<EnrollmentDetails> getAllEnrollments() {
        return enrollmentService.getAllEnrollments();
    }

    @GetMapping("/student/{studentId}")
    public List<String> getCoursesForStudent(@PathVariable Integer studentId) {
        return enrollmentService.getCoursesForStudent(studentId);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String deleteEnrollment(@PathVariable Integer id) {
        try {
            enrollmentService.deleteEnrollment(id);
            return "Enrollment deleted successfully";
        } catch (RuntimeException e) {
            return e.getMessage();
        }
    }

    @GetMapping("/student-enrollments/{studentId}")
    public List<EnrollmentCourse> getStudentEnrollments(@PathVariable Integer studentId) {
        return enrollmentService.getStudentEnrollments(studentId);
    }
}