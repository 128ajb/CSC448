
package com.CSC448.Project.controller;

import com.CSC448.Project.model.animal;
import com.CSC448.Project.service.animalService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class AnimalController {

    private final animalService animalService;

    public AnimalController(animalService animalService) {
        this.animalService = animalService;
    }

    @GetMapping("/animals")
    public String viewAnimals(Model model) {
        model.addAttribute("animals", animalService.getAllAnimals());
        return "viewanimal";
    }

    @GetMapping("/pets/search")
    public String searchAnimals(
            @RequestParam(required = false) String keyword,
            Model model) {

        model.addAttribute("animals", animalService.searchAnimals(keyword));
        model.addAttribute("keyword", keyword);

        return "viewanimal";
    }

    @GetMapping("/animal")
    public String specificAnimal(
            @RequestParam String id,
            Model model,
            RedirectAttributes redirectAttributes) {

        animal selectedAnimal = animalService.findById(id);

        if (selectedAnimal == null) {
            redirectAttributes.addFlashAttribute(
                "errorMessage", "Animal could not be found."
            );
            return "redirect:/animals";
        }

        model.addAttribute("animal", selectedAnimal);

        return "specificanimal";
    }

    @GetMapping("/addanimal")
    public String addAnimalPage() {
        return "addanimal";
    }

    @PostMapping("/animals/add")
    public String addAnimal(
            @RequestParam String name,
            @RequestParam String type,
            @RequestParam String breed,
            @RequestParam String age,
            @RequestParam String gender,
            @RequestParam String size,
            @RequestParam String adoptionStatus,
            @RequestParam String description,
            @RequestParam(required = false) String imageUrl,
            @RequestParam(required = false) String vaccinationStatus,
            @RequestParam(required = false) String spayedNeutered,
            @RequestParam(required = false) String dietaryNeeds,
            @RequestParam(required = false) String behavioralInformation,
            @RequestParam(required = false) String specialCareRequirements) {

        animal newAnimal = new animal(
            null, name, type, breed, age, gender, size,
            adoptionStatus, description, imageUrl,
            vaccinationStatus, spayedNeutered, dietaryNeeds,
            behavioralInformation, specialCareRequirements
        );

        animalService.addAnimal(newAnimal);

        return "redirect:/animals";
    }

    @GetMapping("/editanimal")
    public String editAnimalPage(
            @RequestParam String id,
            Model model) {

        animal selectedAnimal = animalService.findById(id);

        if (selectedAnimal == null) {
            return "redirect:/animals";
        }

        model.addAttribute("animal", selectedAnimal);

        return "editanimal";
    }

    @PostMapping("/animals/update")
    public String updateAnimal(
            @RequestParam String id,
            @RequestParam String name,
            @RequestParam String type,
            @RequestParam String breed,
            @RequestParam String age,
            @RequestParam String gender,
            @RequestParam String size,
            @RequestParam String adoptionStatus,
            @RequestParam String description,
            @RequestParam(required = false) String imageUrl,
            @RequestParam(required = false) String vaccinationStatus,
            @RequestParam(required = false) String spayedNeutered,
            @RequestParam(required = false) String dietaryNeeds,
            @RequestParam(required = false) String behavioralInformation,
            @RequestParam(required = false) String specialCareRequirements) {

        animal updatedAnimal = new animal(
            id, name, type, breed, age, gender, size,
            adoptionStatus, description, imageUrl,
            vaccinationStatus, spayedNeutered, dietaryNeeds,
            behavioralInformation, specialCareRequirements
        );

        animalService.updateAnimal(updatedAnimal);

        return "redirect:/animals";
    }

    @PostMapping("/animals/delete")
    public String deleteAnimal(@RequestParam String id) {
        animalService.deleteAnimal(id);
        return "redirect:/animals";
    }
}
