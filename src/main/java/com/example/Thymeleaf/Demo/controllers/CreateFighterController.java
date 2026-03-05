package com.example.Thymeleaf.Demo.controllers;

import com.example.Thymeleaf.Demo.Model.Fighter;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.ArrayList;
import java.util.List;

@Controller
public class CreateFighterController {

    public static List<Fighter> fighterPool = new ArrayList<>();

    @GetMapping("/register")
    public String showForm(Model model) {
        model.addAttribute("fighter", new Fighter());
        return "createFighter";
    }

    @PostMapping("/register")
    public String processForm(@Valid @ModelAttribute("fighter") Fighter fighter, BindingResult result) {
        if (result.hasErrors()) {
            return "createFighter";
        }
        fighterPool.add(fighter);
        return "redirect:/fighters";
    }
}