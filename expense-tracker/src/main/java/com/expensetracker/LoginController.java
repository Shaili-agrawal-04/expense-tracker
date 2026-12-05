
package com.expensetracker;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class LoginController {

    private final UserRepository userRepository;

    public LoginController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }
    @GetMapping("/login-test")
    @ResponseBody
    public String testLogin() {
        return "Login controller is working!";
    }

    @GetMapping("/login")
    public String showLogin() {
        return "login";
    }

    @PostMapping("/login")
    public String login(
            @RequestParam String username,
            @RequestParam String password) {

        User user = userRepository.findByUsername(username);

        if (user == null) {
            user = userRepository.findByEmail(username);
        }

        if (user == null) {
            return "login";
        }

        if (!user.getPassword().equals(password)) {
            return "login";
        }

        return "dashboard";
    }
}
