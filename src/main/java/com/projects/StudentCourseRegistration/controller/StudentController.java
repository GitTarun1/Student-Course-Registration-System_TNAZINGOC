package com.projects.StudentCourseRegistration.controller;

import java.util.List;
import com.projects.StudentCourseRegistration.model.Student;
import com.projects.StudentCourseRegistration.service.StudentService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/students")
@CrossOrigin("*")
public class StudentController {
    private final StudentService studentService;

    public StudentController(StudentService studentService){
        this.studentService = studentService;
    }

    @PostMapping
    public String addStudent(@RequestBody Student student){
        try {
            studentService.addStudent(student);
            return "Student added successfully";
        } catch (RuntimeException e) {
            return e.getMessage();
        }
    }

    @GetMapping
    public List<Student> getAllStudent(){
        return studentService.getAllStudents();
    }

    @PutMapping("/{id}")
    public String updatestudent(@PathVariable Integer id, @RequestBody Student student){
        try {
            student.setId(id);
            studentService.updateStudent(student);
            return "Student updated successfully";
        } catch (RuntimeException e) {
            return e.getMessage();
        }
    }

    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable Integer id) {
        try {
            studentService.deleteStudent(id);
            return "Student deleted successfully";
        } catch (Exception e) {
            return "Cannot delete student. Student has active enrollments.";
        }
    }
}
