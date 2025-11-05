package com.example.demo.web;

import com.example.demo.entity.Letter;
import com.example.demo.repository.UserAccountRepository;
import com.example.demo.service.LetterService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/letters")
@RequiredArgsConstructor
public class LetterController {
    private final LetterService letterService;
    private final UserAccountRepository users;



    @GetMapping("/new")
    public String form(Model model) {
        model.addAttribute("letter", new Letter());
        return "letters/form";
    }


    @PostMapping
    public String submit(@Valid @ModelAttribute("letter") Letter letter,
                         BindingResult bindingResult,
                         Authentication auth) {
        if (bindingResult.hasErrors()) return "letters/form";
        if (auth != null) {
            users.findByUsername(auth.getName()).ifPresent(letter::setCreatedBy);
        }
        if (!letter.isAnonymous() && (letter.getAuthorName() == null || letter.getAuthorName().isBlank())) {
            bindingResult.rejectValue("authorName", "required", "기명 선택 시 작성자명을 입력하세요");
            return "letters/form";
        }
        letterService.submit(letter);
        return "redirect:/?submitted";
    }
}