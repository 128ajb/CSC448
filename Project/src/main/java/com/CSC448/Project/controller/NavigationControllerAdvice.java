package com.CSC448.Project.controller;

import com.CSC448.Project.model.user;
import com.CSC448.Project.service.userService;

import jakarta.servlet.http.HttpSession;

import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

@ControllerAdvice
public class NavigationControllerAdvice {

    private final userService userService;

    public NavigationControllerAdvice(userService userService) {
        this.userService = userService;
    }

    @ModelAttribute("navUser")
    public user navUser(HttpSession session) {
        String userId = (String) session.getAttribute("userId");

        if (userId == null) {
            return null;
        }

        user currentUser = userService.findById(userId);

        if (currentUser == null) {
            session.invalidate();
        }

        return currentUser;
    }

    @ModelAttribute("navAdmin")
    public boolean navAdmin(HttpSession session) {
        String userId = (String) session.getAttribute("userId");

        if (userId == null) {
            return false;
        }

        user currentUser = userService.findById(userId);

        return currentUser != null && "ADMIN".equals(currentUser.getRole());
    }
}