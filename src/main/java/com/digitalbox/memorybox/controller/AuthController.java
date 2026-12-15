package com.digitalbox.memorybox.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.digitalbox.memorybox.model.User;
import com.digitalbox.memorybox.service.UserService;

import jakarta.servlet.http.HttpSession;

@Controller
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

        @GetMapping("/")
    public String home() {
        return "index";
    }

    // GET - Show login page
    @GetMapping("/login")
    public String loginPage(@RequestParam(required = false) String error,
                           @RequestParam(required = false) String registered,
                           @RequestParam(required = false) String logout,
                           Model model) {
        if (error != null) {
            model.addAttribute("error", "Invalid email or password!");
        }
        if (registered != null) {
            model.addAttribute("registered", "Registration successful! Please login.");
        }
        if (logout != null) {
            model.addAttribute("logout", "You have been logged out.");
        }
        return "login";
    }

    // POST - Handle login form submission
    @PostMapping("/login")
    public String loginUser(@RequestParam String email,
                           @RequestParam String password,
                           HttpSession session,
                           Model model) {
        try {
            User user = userService.findByEmail(email);
            
            // Check password
            if (userService.checkPassword(password, user.getPassword())) {
                session.setAttribute("user", user);
                if ("TEACHER".equalsIgnoreCase(user.getRole())) {
                    return "redirect:/teacher/dashboard";
                } else {
                    return "redirect:/student/dashboard";
                }
            } else {
                model.addAttribute("error", "Invalid email or password!");
                return "login";
            }
        } catch (Exception e) {
            model.addAttribute("error", "Invalid email or password!");
            return "login";
        }
    }

    @GetMapping("/register")
    public String registerPage() {
        return "register";
    }

    @PostMapping("/register")
    public String registerUser(@RequestParam String fullName,
                               @RequestParam String email,
                               @RequestParam String password,
                               @RequestParam String role,
                               Model model) {
        try {
            userService.registerUser(fullName, email, password, role);
            return "redirect:/login?registered=true";
        } catch (RuntimeException e) {
            model.addAttribute("error", e.getMessage());
            return "register";
        }
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login?logout=true";
    }

    @GetMapping("/dashboard")
    public String dashboardRedirect(HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }
        if ("TEACHER".equalsIgnoreCase(user.getRole())) {
            return "redirect:/teacher/dashboard";
        } else {
            return "redirect:/student/dashboard";
        }
    }
}