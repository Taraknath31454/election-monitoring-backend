package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.HashMap;
import java.util.Optional;
import java.util.List;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "*")
public class UserController {

    @Autowired
    private UserRepository userRepository;

    // ✅ Get all users
    @GetMapping
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // ✅ Get user by email
    @GetMapping("/{email}")
    public Map<String, Object> getUserByEmail(@PathVariable String email) {

        Map<String, Object> response = new HashMap<>();

        Optional<User> user = userRepository.findByEmail(email);

        if (user.isPresent()) {
            response.put("success", true);
            response.put("user", user.get());
        } else {
            response.put("success", false);
            response.put("message", "User not found");
        }

        return response;
    }

    // ✅ Delete user
    @DeleteMapping("/{id}")
    public Map<String, Object> deleteUser(@PathVariable Long id) {

        Map<String, Object> response = new HashMap<>();

        if (userRepository.existsById(id)) {
            userRepository.deleteById(id);
            response.put("success", true);
            response.put("message", "User deleted");
        } else {
            response.put("success", false);
            response.put("message", "User not found");
        }

        return response;
    }
}