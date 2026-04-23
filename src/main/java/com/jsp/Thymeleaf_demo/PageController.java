package com.jsp.Thymeleaf_demo;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
public class PageController {

    @Autowired
    private UserRepository repo;

    @GetMapping("/")
    public String showForm(Model model) {
        model.addAttribute("user", new User());
        return "register";
    }

    @PostMapping("/register")
    public String save(@Valid @ModelAttribute("user") User user,
                       BindingResult result,
                       Model model) {

        if (result.hasErrors()) {
            return "register";
        }

        try {
            repo.save(user);
            model.addAttribute("success", "Saved successfully");
        } catch (Exception e) {
            model.addAttribute("error", "Email already exists");
        }

        return "register";
    }
}