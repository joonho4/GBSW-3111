package com.example.demo.web;


import com.example.demo.service.LetterService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@RequiredArgsConstructor
public class HomeController {
    private final LetterService letterService;

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("letters", letterService.findAll());
        return "index";
    }
}