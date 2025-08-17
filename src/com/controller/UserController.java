package com.controller;

import com.entity.User;
import com.service.UserService;

public class UserController {

    public String saveUser(User user) {
        UserService service = new UserService();
        return service.saveUser(user);
    }

    public String loginUser(String email, String password) {
        UserService service = new UserService();
        return service.loginUser(email, password);
    }

    public String forgotPassword(String email, String newPassword) {
        UserService service = new UserService();
        return service.forgotPassword(email, newPassword);
    }
}
