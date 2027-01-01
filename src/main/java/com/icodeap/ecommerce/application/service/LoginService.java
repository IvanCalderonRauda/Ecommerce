package com.icodeap.ecommerce.application.service;

import com.icodeap.ecommerce.domain.User;
import jakarta.servlet.http.HttpSession;

public class LoginService {
    private final UserService userService;

    public LoginService(UserService userService) {
        this.userService = userService;
    }

    public boolean access(String username, String password, HttpSession session) {
        User user = userService.findByUsername(username);
        if (user != null && user.getPassword().equals(password)) {
            session.setAttribute("iduser", user.getId());
            return true;
        }
        return false;
    }
}
