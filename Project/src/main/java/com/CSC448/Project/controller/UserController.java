
package com.CSC448.Project.controller;

import com.CSC448.Project.model.user;
import com.CSC448.Project.service.userService;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import jakarta.servlet.http.HttpSession;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class UserController {

    private final userService userService;

    public UserController(userService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public String register(
            @RequestParam String firstName,
            @RequestParam String lastName,
            @RequestParam String email,
            @RequestParam String password,
            RedirectAttributes redirectAttributes) {

        try {
            userService.registerUser(firstName, lastName, email, password);

            redirectAttributes.addFlashAttribute(
                "successMessage",
                "Account created successfully. Please sign in."
            );

            return "redirect:/login";

        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute(
                "errorMessage",
                e.getMessage()
            );

            return "redirect:/register";
        }
    }
        @PostMapping("/login")
    public String login(
            @RequestParam String email,
            @RequestParam String password,
            HttpSession session,
            RedirectAttributes redirectAttributes) {
                
        System.out.println("login post recieved");
        user existingUser = userService.findByEmail(email);

        if (existingUser != null &&
            userService.checkPassword(password, existingUser.getPasswordHash())) {

            session.setAttribute("userId", existingUser.getId());

            return "redirect:/account";
        }

        redirectAttributes.addFlashAttribute(
            "errorMessage",
            "Invalid email or password."
        );

        return "redirect:/login";
    }

    @GetMapping("/logout")
public String logout(HttpSession session) {
    session.invalidate();
    return "redirect:/";
}

@PostMapping("/account/update")
public String updateAccount(
        @RequestParam String firstName,
        @RequestParam String lastName,
        @RequestParam String email,
        @RequestParam(required = false) String password,
        HttpSession session,
        RedirectAttributes redirectAttributes) {

    String userId = (String) session.getAttribute("userId");

    if (userId == null) {
        return "redirect:/login";
    }

    try {
        boolean updated = userService.updateUserProfile(
            userId,
            firstName.trim(),
            lastName.trim(),
            email.trim(),
            password
        );

        if (!updated) {
            redirectAttributes.addFlashAttribute(
                "errorMessage", "Account could not be found.");
            return "redirect:/login";
        }

        redirectAttributes.addFlashAttribute(
            "successMessage", "Your account has been updated.");

    } catch (IllegalArgumentException e) {
        redirectAttributes.addFlashAttribute(
            "errorMessage", e.getMessage());
    }

    return "redirect:/account";
}
}
