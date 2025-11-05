package com.example.demo.web;

import com.example.demo.dto.SignupForm;
import com.example.demo.service.UserAccountService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
@RequiredArgsConstructor
public class AuthController {

    private final UserAccountService accountService;

    @GetMapping("/login")
    public String login() { return "auth/login"; }

    @GetMapping("/signup")
    public String signupForm(Model model) {
        model.addAttribute("form", new SignupForm());
        return "auth/signup";
    }

    @PostMapping("/signup")
    public String signupSubmit(
            @Valid @ModelAttribute("form") SignupForm form,
            BindingResult binding
    ) {
        if (!form.getPassword().equals(form.getConfirmPassword())) {
            binding.rejectValue("confirmPassword", "mismatch", "비밀번호가 일치하지 않습니다.");
        }
        if (binding.hasErrors()) return "auth/signup";

        try {
            accountService.register(form.getUsername(), form.getPassword(), form.getDisplayName());
        } catch (IllegalArgumentException e) {
            binding.rejectValue("username", "duplicate", e.getMessage());
            return "auth/signup";
        }

        // 회원가입 완료 → 로그인 페이지로
        return "redirect:/login?registered";
    }
}