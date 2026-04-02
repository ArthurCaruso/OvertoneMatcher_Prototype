package com.arthur.protoharm.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Controller
public class HarmonicController {

    @GetMapping("/")
    public String index() {
        return "index";
    }

    @PostMapping("/harmonics")
    public String calculate(@RequestParam double frequency, Model model) {

        List<Double> harmonics = new ArrayList<>();

        for (int n = 1; n <= 10; n++) {
            harmonics.add(n * frequency);
        }

        model.addAttribute("frequency", frequency);
        model.addAttribute("harmonics", harmonics);

        return "index";
    }
}