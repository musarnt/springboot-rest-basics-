package com.riwi.demo.controllers;

import com.riwi.demo.services.CoderService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class CoderViewController {

    private final CoderService service;

    public CoderViewController(CoderService service) {
        this.service = service;
    }

    @GetMapping("/coders/view")
    public String view(Model model) {
        model.addAttribute("coders", service.getAll());
        return "coders";
    }
}