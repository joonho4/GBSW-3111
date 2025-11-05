package com.example.demo.web;

import com.example.demo.entity.Letter;
import com.example.demo.service.LetterService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin")
@RequiredArgsConstructor
public class AdminController {
    private final LetterService letterService;

    @GetMapping("/")
    public String list(Model model) {
        model.addAttribute("letters", letterService.findAll());
        return "admin/list";
    }


    @GetMapping("/{id}")
    public String detail(@PathVariable Long id, Model model) {
        model.addAttribute("letter", letterService.findById(id));
        return "admin/detail";
    }


    @PostMapping("/{id}/status")
    public String change(@PathVariable Long id, @RequestParam Letter.Status status) {
        letterService.changeStatus(id, status);
        return "redirect:/admin/" + id + "?updated";
    }
}