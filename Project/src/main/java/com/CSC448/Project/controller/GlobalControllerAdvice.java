
package com.CSC448.Project.controller;

import com.CSC448.Project.model.user;
import com.CSC448.Project.service.userService;

import jakarta.servlet.http.HttpSession;

import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

@ControllerAdvice
public class GlobalControllerAdvice {

    private final userService userService;

    public GlobalControllerAdvice(userService userService) {
        this.userService = userService;
    }

    @ModelAttribute("currentUser")
public user getCurrentUser(HttpSession session) {

    String userId = (String) session.getAttribute("userId");

    System.out.println("GLOBAL NAV USER ID: " + userId);

    if (userId == null) {
        return null;
    }

    user currentUser = userService.findById(userId);

    System.out.println("GLOBAL NAV USER: " + currentUser);

    return currentUser;
}
}
