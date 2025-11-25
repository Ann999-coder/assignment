package com.example.validation.controllers;

import com.example.validation.dto.RegistrationForm;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import org.springframework.ui.Model;


@Controller
public class RegistrationController {
    // MVC version (HTML)
    @GetMapping("/register")
    public String showRegisterForm(Model model) {
        model.addAttribute("registrationForm", new RegistrationForm());
        return "register";
    }
    @PostMapping("/register")
    public String register(
            @Valid RegistrationForm form,
            BindingResult result) {

        if (result.hasErrors()) {
            return "register"; // return view with errors
        }

        return "success";
    }

    // REST version (JSON API)
    @PostMapping("/api/register")
    @ResponseBody
    public String registerApi(@Valid @RequestBody RegistrationForm form) {
        return "Registered OK";
    }
}
