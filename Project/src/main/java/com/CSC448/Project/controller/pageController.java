
package com.CSC448.Project.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class pageController {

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

    @GetMapping("/foster")
    public String fosterAnimal() {
        return "fosteranimal";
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
public String account() {
    return "account";
}
}
