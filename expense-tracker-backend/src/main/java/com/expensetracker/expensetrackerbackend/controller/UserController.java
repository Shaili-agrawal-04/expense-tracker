
package com.expensetracker.expensetrackerbackend.controller;
import com.expensetracker.expensetrackerbackend.dto.LoginRequest;
import com.expensetracker.expensetrackerbackend.entity.User;
import com.expensetracker.expensetrackerbackend.service.UserService;
import org.springframework.web.bind.annotation.*;
import java.util.Optional;
import org.springframework.http.ResponseEntity;
import com.expensetracker.expensetrackerbackend.dto.LoginResponse;


import java.util.List;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "*")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public User createUser(@RequestBody User user) {
        return userService.saveUser(user);
    }

    @GetMapping
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {

        Optional<User> userOptional = userService.loginUser(request);

        if (userOptional.isEmpty()) {
            return ResponseEntity.status(401)
                    .body("Invalid email or password!");
        }

        User user = userOptional.get();

        LoginResponse response = new LoginResponse(
                user.getId(),
                user.getName(),
                user.getEmail()
        );

        return ResponseEntity.ok(response);
    }
}
