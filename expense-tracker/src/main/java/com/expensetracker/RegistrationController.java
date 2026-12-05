
package com.expensetracker;
import org.springframework.ui.Model;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;
import java.util.Map;

@Controller
public class RegistrationController {

    @GetMapping("/register")
    public String showRegisterPage() {
        return "register";
    }

    @PostMapping("/register")
    public String register(
            @RequestParam String fullName,
            @RequestParam String username,
            @RequestParam String email,
            @RequestParam String password,
            @RequestParam String confirmPassword,
            Model model)  {

        if (!password.equals(confirmPassword)) {
            model.addAttribute("error", "Passwords do not match!");
            return "register";
        }

        try {
            RestTemplate restTemplate = new RestTemplate();

            Map<String, String> user = Map.of(
                    "name", fullName,
                    "email", email,
                    "password", password
            );

            restTemplate.postForEntity(
                    "http://localhost:8081/api/users",
                    user,
                    String.class
            );

            return "redirect:/login";

        } catch (Exception e) {
            e.printStackTrace();

            model.addAttribute(
                    "error",
                    "This email is already registered or something went wrong. Please try again."
            );

            return "register";
        }
    }
}
