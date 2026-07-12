package com.projects.StudentCourseRegistration.service;

import com.projects.StudentCourseRegistration.model.User;
import com.projects.StudentCourseRegistration.repository.UserRepository;
import com.projects.StudentCourseRegistration.security.SecurityUtil;
import com.projects.StudentCourseRegistration.exception.InvalidRequestException;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User authenticate(String username, String password) {
        if (username == null || username.trim().isEmpty()) {
            throw new InvalidRequestException("Username cannot be empty");
        }
        if (password == null || password.trim().isEmpty()) {
            throw new InvalidRequestException("Password cannot be empty");
        }

        User user = userRepository.findByUsername(username);
        if (user != null && SecurityUtil.checkPassword(password, user.getPassword())) {
            return user;
        }
        return null;
    }
}
