package com.icodeap.ecommerce.application.service;

import com.icodeap.ecommerce.domain.User;
import com.icodeap.ecommerce.domain.UserType;

import java.time.LocalDateTime;

public class RegistrationService {
    private final UserService userService;

    public RegistrationService(UserService userService) {
        this.userService = userService;
    }

    public User createUser(User user) {
        user.setUserType(UserType.USER);
        user.setDateCreated(LocalDateTime.now());
        return userService.saveUser(user);
    }
}
