package com.example.api_application.service;

import jav.util.List;

import org.springframework.stereotype.Service;

import com.example.database_module.entity.User;
import com.example.database_module.service.TestService;


@Service
public class SampleService {

    @Autowired
    private UserService userService;

    public String getMessage() {
        return userService.getMessage();
    }

    public List<User> getUsers() {
        return userService.getUsers();
    }

    public User createUser(User user) {
        return userService.createUser(user);
    }

    public Optional<User> getUserById(Long id) {
        return userService.getUserById(id);
    }
    public User updateUser(Long id, User updatedUser) {
        return userService.updateUser(user);
    }

    public void deleteUser(Long id) {
        userService.deleteUser(id);
    }

}