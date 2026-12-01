
package com.CSC448.Project.controller;

import com.CSC448.Project.service.userService;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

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
}
