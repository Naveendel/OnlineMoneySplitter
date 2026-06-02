package com.project.onlinepaymentsplitter.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.project.onlinepaymentsplitter.entity.User;
import com.project.onlinepaymentsplitter.service.UserService;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    // ✅ Register new user
    @PostMapping("/register")
    public ResponseEntity<User> registerUser(@RequestBody User user) {
        if (userService.findByEmail(user.getEmail()) != null) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build(); // 409 if email exists
        }
        User savedUser = userService.insertUserDetails(user);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedUser);
    }

    // ✅ Login
    @PostMapping("/login")
    public ResponseEntity<User> login(@RequestBody User loginRequest) {
        User existingUser = userService.findByEmail(loginRequest.getEmail());
        if (existingUser != null &&
            existingUser.getPasswordHash().equals(loginRequest.getPasswordHash())) {
            return ResponseEntity.ok(existingUser);
        }
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build(); // 401
    }

    // ✅ Fetch all users
    @GetMapping
    public List<User> fetchUserDetails() {
        return userService.fetchUserDetails();
    }

    // ✅ Delete user by ID
    @DeleteMapping("/{userId}")
    public ResponseEntity<String> deleteUserData(@PathVariable int userId) {
        return ResponseEntity.ok(userService.deleteUserData(userId));
    }

    // ✅ Update user
    @PutMapping("/{userId}")
    public ResponseEntity<String> updateUserData(@PathVariable int userId, @RequestBody User data) {
        return ResponseEntity.ok(userService.updateUserData(userId, data));
    }
}
