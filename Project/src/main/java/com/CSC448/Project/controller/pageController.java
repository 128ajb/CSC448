
package com.CSC448.Project.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import com.CSC448.Project.model.user;
import com.CSC448.Project.service.userService;

import jakarta.servlet.http.HttpSession;

import org.springframework.ui.Model;
import com.CSC448.Project.service.applicationService;

@Controller
public class pageController {
private final userService userService;
private final applicationService applicationService;
public pageController(userService userService, applicationService applicationService) {
    this.userService = userService;
    this.applicationService = applicationService;
}
    @GetMapping("/")
    public String home() {
        return "index";
    }



    @GetMapping("/adoption")
    public String adoptionApplication() {
        return "adoptionapplication";
    }



@GetMapping("/admin")
public String adminView(HttpSession session) {

    String userId = (String) session.getAttribute("userId");

    // User must be logged in.
    if (userId == null) {
        return "redirect:/login";
    }

    // Retrieve the actual user from storage.
    user currentUser = userService.findById(userId);

    // Invalidate session if the account no longer exists.
    if (currentUser == null) {
        session.invalidate();
        return "redirect:/login";
    }

    // Only administrators can access this page.
    if (!"ADMIN".equals(currentUser.getRole())) {
        return "redirect:/";
    }

    return "adminview";
}



@GetMapping("/changepassword")
public String changePassword() {
    return "changepassword";
}

@GetMapping("/register")
public String createAccount() {
    return "createaccount";
}

@GetMapping("/login")
public String login() {
    return "login";
}


@GetMapping("/volunteer")
public String volunteer() {
    return "volunteer";
}



@GetMapping("/contactus")
public String contactUs() {
    return "contactus";
}

@GetMapping("/account")
public String account(HttpSession session, Model model) {

    String userId = (String) session.getAttribute("userId");

    System.out.println("Account page userId: " + userId);

    if (userId == null) {
        return "redirect:/login";
    }

    user currentUser = userService.findById(userId);

    System.out.println("Account page user: " + currentUser);

    if (currentUser == null) {
        return "redirect:/login";
    }

    model.addAttribute("user", currentUser);
    model.addAttribute("applications",
    applicationService.getApplicationsByUser(userId));
    return "account";
}
}
