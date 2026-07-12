package com.projects.StudentCourseRegistration.controller;

import com.projects.StudentCourseRegistration.model.Course;
import com.projects.StudentCourseRegistration.service.CourseService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/courses")
@CrossOrigin("*")
public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    // CREATE
    @PostMapping
    public String addCourse(@RequestBody Course course) {
        try {
            courseService.addCourse(course);
            return "Course added successfully";
        } catch (RuntimeException e) {
            return e.getMessage();
        }
    }

    // READ
    @GetMapping
    public List<Course> getAllCourses() {
        return courseService.getAllCourses();
    }

    // UPDATE
    @PutMapping("/{id}")
    public String updateCourse(@PathVariable Integer id, @RequestBody Course course) {
        try {
            course.setId(id);
            courseService.updateCourse(course);
            return "Course updated successfully";
        } catch (RuntimeException e) {
            return e.getMessage();
        }
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String deleteCourse(@PathVariable Integer id) {
        try {
            courseService.deleteCourse(id);
            return "Course deleted successfully";
        } catch (Exception e) {
            return "Cannot delete course. Students are enrolled in this course.";
        }
    }
}
