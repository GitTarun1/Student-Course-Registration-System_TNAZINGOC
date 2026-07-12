package com.projects.StudentCourseRegistration.controller;

import com.projects.StudentCourseRegistration.model.LoginRequest;
import com.projects.StudentCourseRegistration.model.User;
import com.projects.StudentCourseRegistration.service.UserService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/login")
@CrossOrigin("*")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public User login(@RequestBody LoginRequest request) {

        return userService.authenticate(
                request.getUsername(),
                request.getPassword()
        );
    }
}