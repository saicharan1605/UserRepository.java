package com.example.employee_management.controller;

import com.example.employee_management.model.User;
import com.example.employee_management.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import jakarta.servlet.http.HttpSession;

@Controller
public class LoginController {
    
    @Autowired
    private UserService userService;
    
    @GetMapping("/login")
    public String showLoginForm() {
        return "login";
    }
    
    @PostMapping("/login")
    public String loginUser(
            @RequestParam String username,
            @RequestParam String password,
            HttpSession session,
            Model model) {
        
        try {
            // Find user by username
            User user = userService.findByUsername(username);
            
            if (user == null) {
                model.addAttribute("error", "Username not found!");
                model.addAttribute("username", username);
                return "login";
            }
            
            // Validate password (in production, use BCrypt or similar)
            if (!user.getPassword().equals(password)) {
                model.addAttribute("error", "Invalid password!");
                model.addAttribute("username", username);
                return "login";
            }
            
            // Store user in session
            session.setAttribute("user", user);
            session.setAttribute("userId", user.getId());
            session.setAttribute("username", user.getUsername());
            
            model.addAttribute("success", "Login successful!");
            return "redirect:/dashboard";
            
        } catch (Exception e) {
            model.addAttribute("error", "An error occurred during login. Please try again.");
            return "login";
        }
    }
    
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
    
    @GetMapping("/dashboard")
    public String showDashboard(HttpSession session, Model model) {
        Object user = session.getAttribute("username");
        
        if (user == null) {
            return "redirect:/login";
        }
        
        model.addAttribute("username", user);
        return "dashboard";
    }
}
