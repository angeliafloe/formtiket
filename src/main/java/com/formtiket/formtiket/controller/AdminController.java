package com.formtiket.formtiket.controller;

import com.formtiket.formtiket.entity.Users;
import com.formtiket.formtiket.repository.UserRepository;

import jakarta.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final UserRepository userRepository;

    public AdminController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @GetMapping("/dashboard")
    public String dashboard(HttpSession session, Model model) {

        Users user = (Users) session.getAttribute("user");

        if (user != null) {
            model.addAttribute("name", user.getName());
        }

        List<Users> customers = userRepository.findByRole("CUSTOMER");

        model.addAttribute("customers", customers);

        return "admin-dashboard";
    }
    
    @GetMapping("/users")
    public String manageUsers(Model model) {

        List<Users> customers =
                userRepository.findByRole("CUSTOMER");

        model.addAttribute("customers", customers);

        return "customer-list";
}
}