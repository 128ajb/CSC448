
package com.CSC448.Project.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import com.CSC448.Project.model.user;
import com.CSC448.Project.service.userService;

import jakarta.servlet.http.HttpSession;

import org.springframework.ui.Model;


@Controller
public class pageController {
private final userService userService;

public pageController(userService userService) {
    this.userService = userService;
}
    @GetMapping("/")
    public String home() {
        return "index";
    }

    @GetMapping("/animals")
    public String viewAnimals() {
        return "viewanimal";
    }

    @GetMapping("/adoption")
    public String adoptionApplication() {
        return "adoptionapplication";
    }

    @GetMapping("/applications")
public String applicationView() {
    return "applicationview";
}

@GetMapping("/admin")
public String adminView() {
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

@GetMapping("/animal")
public String specificAnimal() {
    return "specificanimal";
}

@GetMapping("/volunteer")
public String volunteer() {
    return "volunteer";
}

@GetMapping("/addanimal")
public String addAnimal() {
    return "addanimal";
}

@GetMapping("/editanimal")
public String editAnimal() {
    return "editanimal";
}

@GetMapping("/contactus")
public String contactUs() {
    return "contactus";
}
@GetMapping("/account")
public String account(HttpSession session, Model model) {

    String userId = (String) session.getAttribute("userId");

    if (userId == null) {
        return "redirect:/login";
    }

    user currentUser = userService.findById(userId);

    if (currentUser == null) {
        return "redirect:/login";
    }

    model.addAttribute("user", currentUser);

    return "account";
}
}
