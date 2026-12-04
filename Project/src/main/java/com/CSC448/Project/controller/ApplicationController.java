package com.CSC448.Project.controller;

import com.CSC448.Project.model.user;
import com.CSC448.Project.service.userService;
import com.CSC448.Project.service.applicationService;

import jakarta.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class ApplicationController {

    private final applicationService applicationService;
    private final userService userService;

    public ApplicationController(
            applicationService applicationService,
            userService userService) {

        this.applicationService = applicationService;
        this.userService = userService;
    }

    private user getLoggedInUser(HttpSession session) {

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

    private boolean isAdmin(HttpSession session) {

        user currentUser = getLoggedInUser(session);

        return currentUser != null &&
               "ADMIN".equals(currentUser.getRole());
    }

    @GetMapping("/application-test")
public String applicationTest() {
    return "ApplicationController is working!";
}

    @PostMapping("/adoption/submit")
    public String submitApplication(
            @RequestParam String animalId,
            @RequestParam String phone,
            @RequestParam String address,
            @RequestParam String reason,
            HttpSession session,
            RedirectAttributes redirectAttributes) {

        user currentUser = getLoggedInUser(session);

        if (currentUser == null) {
            redirectAttributes.addFlashAttribute(
                "errorMessage",
                "Please sign in before submitting an adoption application."
            );

            return "redirect:/login";
        }

        if (animalId.trim().isEmpty() ||
            phone.trim().isEmpty() ||
            address.trim().isEmpty() ||
            reason.trim().isEmpty()) {

            redirectAttributes.addFlashAttribute(
                "errorMessage",
                "Please complete all application fields."
            );

            return "redirect:/adoption";
        }

        applicationService.submitApplication(
            currentUser.getId(),
            animalId.trim(),
            phone.trim(),
            address.trim(),
            reason.trim()
        );

        redirectAttributes.addFlashAttribute(
            "successMessage",
            "Your adoption application has been submitted."
        );

        return "redirect:/adoption";
    }

    @GetMapping("/applications")
    public String viewApplications(
            HttpSession session,
            Model model,
            RedirectAttributes redirectAttributes) {

        user currentUser = getLoggedInUser(session);

        if (currentUser == null) {
            return "redirect:/login";
        }

        if (!"ADMIN".equals(currentUser.getRole())) {
            redirectAttributes.addFlashAttribute(
                "errorMessage",
                "You do not have permission to view applications."
            );

            return "redirect:/";
        }

        model.addAttribute(
            "applications",
            applicationService.getAllApplications()
        );

        return "applicationview";
    }

    @PostMapping("/applications/status")
    public String updateApplicationStatus(
            @RequestParam String applicationId,
            @RequestParam String status,
            HttpSession session,
            RedirectAttributes redirectAttributes) {

        user currentUser = getLoggedInUser(session);

        if (currentUser == null) {
            return "redirect:/login";
        }

        if (!"ADMIN".equals(currentUser.getRole())) {
            redirectAttributes.addFlashAttribute(
                "errorMessage",
                "You do not have permission to update applications."
            );

            return "redirect:/";
        }

        try {
            boolean updated = applicationService.updateApplicationStatus(
                applicationId,
                status
            );

            if (!updated) {
                redirectAttributes.addFlashAttribute(
                    "errorMessage",
                    "Application could not be found."
                );
            } else {
                redirectAttributes.addFlashAttribute(
                    "successMessage",
                    "Application status updated."
                );
            }

        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute(
                "errorMessage",
                e.getMessage()
            );
        }

        return "redirect:/applications";
    }
}