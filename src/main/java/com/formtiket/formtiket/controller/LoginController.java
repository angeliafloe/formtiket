package com.formtiket.formtiket.controller;

import com.formtiket.formtiket.entity.Users;
import com.formtiket.formtiket.repository.UserRepository;

import jakarta.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Optional;
import java.util.UUID;

@Controller
public class LoginController {

    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    public LoginController(UserRepository userRepository,
                           BCryptPasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @GetMapping("/login")
    public String loginPage(
        @RequestParam(required = false) String registered,
        Model model) {

    if ("true".equals(registered)) {
        model.addAttribute("success",
                "Registration successful! Please login.");
    }

    return "login";
}

    @GetMapping("/register")
    public String registerPage() {
        return "register";
    }

    @PostMapping("/login")
    public String login(
            @RequestParam String email,
            @RequestParam String password,
            Model model,
            HttpSession session) {

        Optional<Users> userOpt = userRepository.findByEmail(email);

        if (userOpt.isEmpty()) {
            model.addAttribute("error", "Email not found");
            return "login";
        }

        Users user = userOpt.get();

        if (!passwordEncoder.matches(password, user.getPassword())) {
            model.addAttribute("error", "Wrong password");
            return "login";
        }

        session.setAttribute("user", user);

        if ("ADMIN".equals(user.getRole())) {
            return "redirect:/admin/dashboard";
        }

        return "redirect:/customer/page";
    }

@PostMapping("/register")
public String register(
        @RequestParam String name,
        @RequestParam String email,
        @RequestParam String password,
        @RequestParam String phoneNum,
        Model model,
        RedirectAttributes redirectAttributes) {

    if (userRepository.findByEmail(email).isPresent()) {
        model.addAttribute("error", "Email already exists");
        return "register";
    }

    Users user = new Users();
    user.setUserId(UUID.randomUUID().toString());
    user.setName(name);
    user.setEmail(email);
    user.setPassword(passwordEncoder.encode(password));
    user.setPhoneNum(phoneNum);
    user.setRole("CUSTOMER");

    userRepository.save(user);

    redirectAttributes.addFlashAttribute(
            "success",
            "Registration successful! Please login.");

    return "redirect:/login";
}
    

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}