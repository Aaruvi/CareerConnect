
package com.example.careerconnect.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.careerconnect.Service.RegistrationService;

@Controller
public class AuthController {

    @Autowired
    private RegistrationService registrationService;

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/register")
    public String register() {
        return "register";
    }

    @PostMapping("/register")
    public String registerUser(
            @RequestParam String fullName,
            @RequestParam String email,
            @RequestParam String password,
            @RequestParam String role,
            @RequestParam(required = false) String companyName,
            @RequestParam(required = false) String industry,
            @RequestParam(required = false) String website,
            @RequestParam(required = false) String companyLocation,
            @RequestParam(required = false) String designation,
            Model model) {

        try {
            String result = registrationService.registerUser(
                    fullName,
                    email,
                    password,
                    role,
                    companyName,
                    industry,
                    website,
                    companyLocation,
                    designation
            );

            if ("Registration successful!".equals(result)) {
                return "redirect:/login?registered";
            }

            model.addAttribute("error", result);
            return "register";

        } catch (RuntimeException e) {
            model.addAttribute("error", e.getMessage());
            return "register";
        }
    }
}
