package com.projects.StudentCourseRegistration.service;

import com.projects.StudentCourseRegistration.model.Course;
import com.projects.StudentCourseRegistration.repository.CourseRepository;
import com.projects.StudentCourseRegistration.exception.InvalidRequestException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {

    private final CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    public void addCourse(Course course) {
        if (course.getCourseName() == null || course.getCourseName().trim().isEmpty()) {
            throw new InvalidRequestException("Course name cannot be empty");
        }
        if (course.getCourseCode() == null || course.getCourseCode().trim().isEmpty()) {
            throw new InvalidRequestException("Course code cannot be empty");
        }
        if (course.getCredits() == null || course.getCredits() <= 0) {
            throw new InvalidRequestException("Credits must be greater than 0");
        }
        if (course.getAvailableSeats() == null || course.getAvailableSeats() < 0) {
            throw new InvalidRequestException("Available seats cannot be negative");
        }
        courseRepository.addCourse(course);
    }

    public List<Course> getAllCourses() {
        return courseRepository.getAllCourses();
    }

    public void updateCourse(Course course) {
        if (course.getId() == null) {
            throw new InvalidRequestException("Course ID is required for updates");
        }
        if (course.getCourseName() == null || course.getCourseName().trim().isEmpty()) {
            throw new InvalidRequestException("Course name cannot be empty");
        }
        if (course.getCourseCode() == null || course.getCourseCode().trim().isEmpty()) {
            throw new InvalidRequestException("Course code cannot be empty");
        }
        if (course.getCredits() == null || course.getCredits() <= 0) {
            throw new InvalidRequestException("Credits must be greater than 0");
        }
        if (course.getAvailableSeats() == null || course.getAvailableSeats() < 0) {
            throw new InvalidRequestException("Available seats cannot be negative");
        }
        courseRepository.updateCourse(course);
    }

    public void deleteCourse(Integer id) {
        if (id == null) {
            throw new InvalidRequestException("Course ID cannot be null");
        }
        courseRepository.deleteCourse(id);
    }
}
