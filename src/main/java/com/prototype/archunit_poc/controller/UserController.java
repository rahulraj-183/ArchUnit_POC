package com.prototype.archunit_poc.controller;

import com.prototype.archunit_poc.model.User;
import com.prototype.archunit_poc.repository.UserRepository;
import com.prototype.archunit_poc.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/users")
public class UserController {

    private final UserService userService;
//    private final UserRepository userRepository;

    @GetMapping
    public List<User> getUsers() {
        return userService.getAllUsers();
//        return userRepository.findAll();
    }
}
