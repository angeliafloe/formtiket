package com.formtiket.formtiket.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.formtiket.formtiket.entity.Users;
import org.springframework.ui.Model;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/customer")
public class CustomerController {

    @GetMapping("/page")
public String page(HttpSession session, Model model) {

    Users user = (Users) session.getAttribute("user");

    if (user != null) {
        model.addAttribute("name", user.getName());
    }

    return "customer-page";
}
}