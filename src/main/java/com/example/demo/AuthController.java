package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    // ✅ SIGNUP
    @PostMapping("/signup")
    public Map<String, Object> register(@RequestBody Map<String, String> request) {

        String name = request.get("name");
        String email = request.get("email");
        String password = request.get("password");
        String requestedRole = request.get("role");

        Map<String, Object> response = new HashMap<>();

        if (userRepository.existsByEmail(email)) {
            response.put("success", false);
            response.put("message", "User already exists");
            return response;
        }

        // ✅ FORCE ROLE
        String role = "CITIZEN";

        if (requestedRole != null && !requestedRole.equalsIgnoreCase("ADMIN")) {
            role = requestedRole.toUpperCase();
        }

        User user = new User();
        user.setName(name);
        user.setEmail(email);
        user.setPassword(password); // plain text for now
        user.setRole(role);

        userRepository.save(user);

        response.put("success", true);
        response.put("message", "User registered successfully");
        response.put("role", role);

        return response;
    }

    // ✅ LOGIN
    @PostMapping("/login")
    public Map<String, Object> login(@RequestBody Map<String, String> request) {

        String email = request.get("email");
        String password = request.get("password");

        Map<String, Object> response = new HashMap<>();

        Optional<User> userOpt = userRepository.findByEmail(email);

        if (userOpt.isPresent()) {
            User user = userOpt.get();

            if (user.getPassword().equals(password)) {

                response.put("success", true);
                response.put("message", "Login successful");
                response.put("role", user.getRole());
                response.put("email", user.getEmail());
                response.put("name", user.getName());

                return response;
            }
        }

        response.put("success", false);
        response.put("message", "Invalid credentials");

        return response;
    }
}