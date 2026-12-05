
package com.expensetracker.expensetrackerbackend.service;
import org.springframework.security.crypto.password.PasswordEncoder;
import com.expensetracker.expensetrackerbackend.entity.User;
import com.expensetracker.expensetrackerbackend.repository.UserRepository;
import org.springframework.stereotype.Service;
import com.expensetracker.expensetrackerbackend.dto.LoginRequest;
import java.util.Optional;
import java.util.List;

@Service
public class UserService {
    private final PasswordEncoder passwordEncoder;
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository,
                       PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public User saveUser(User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return userRepository.save(user);
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
    public Optional<User> loginUser(LoginRequest request) {

        Optional<User> userOptional =
                userRepository.findByEmail(request.getEmail());

        if (userOptional.isEmpty()) {
            return Optional.empty();
        }

        User user = userOptional.get();

        if (passwordEncoder.matches(
                request.getPassword(),
                user.getPassword())) {
            return Optional.of(user);
        }

        return Optional.empty();
    }
}
