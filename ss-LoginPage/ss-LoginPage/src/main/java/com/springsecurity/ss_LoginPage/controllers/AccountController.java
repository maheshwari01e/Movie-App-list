package com.springsecurity.ss_LoginPage.controllers;

import com.springsecurity.ss_LoginPage.model.AppUser;
import com.springsecurity.ss_LoginPage.model.RegisterDto;
import com.springsecurity.ss_LoginPage.repository.AppUserRepository;
import jakarta.validation.Valid;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.Date;

@Controller
public class AccountController {

    private final AppUserRepository repo;
    private final PasswordEncoder passwordEncoder;

    public AccountController(AppUserRepository repo, PasswordEncoder passwordEncoder) {
        this.repo = repo;
        this.passwordEncoder = passwordEncoder;
    }

    // ================= REGISTER =================

    @GetMapping("/register")
    public String showRegister(@ModelAttribute("registerDto") RegisterDto registerDto) {
        return "register";
    }

    @PostMapping("/register")
    public String processRegister(
            @Valid @ModelAttribute("registerDto") RegisterDto registerDto,
            BindingResult result
    ) {

        // Normalize email
        String email = registerDto.getEmail().trim().toLowerCase();
        registerDto.setEmail(email);

        // Password match check
        if (!registerDto.getPassword().equals(registerDto.getConfirmPassword())) {
            result.rejectValue(
                    "confirmPassword",
                    "error.confirmPassword",
                    "Password and Confirm Password do not match"
            );
        }

        // Email already exists check
        if (repo.findByEmailIgnoreCase(email) != null) {
            result.rejectValue(
                    "email",
                    "error.email",
                    "Email already exists"
            );
        }

        // Validation errors
        if (result.hasErrors()) {
            return "register";
        }

        // Save user
        AppUser user = new AppUser();
        user.setFirstName(registerDto.getFirstName());
        user.setLastName(registerDto.getLastName());
        user.setEmail(email);
        user.setPhone(registerDto.getPhone());
        user.setAddress(registerDto.getAddress());
        user.setRole("CLIENT");
        user.setCreatedAt(new Date());
        user.setPassword(passwordEncoder.encode(registerDto.getPassword()));

        repo.save(user);

        return "redirect:/login";
    }

    // ================= LOGIN =================

    @GetMapping("/login")
    public String login() {
        return "login";
    }
}


