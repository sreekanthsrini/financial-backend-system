package com.sreekanth.financebackend.controller;

import com.sreekanth.financebackend.entity.User;
import com.sreekanth.financebackend.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;

    // Helper method for role check
    private void checkAdmin(String role) {
        if (!role.equals("ADMIN")) {
            throw new RuntimeException("Access Denied: Admin only");
        }
    }

    // CREATE USER (ADMIN ONLY)
    @PostMapping
    public User createUser(@RequestBody User user,
                           @RequestParam String role) {
        checkAdmin(role);
        return userService.createUser(user);
    }

    // GET ALL USERS (ALL ROLES)
    @GetMapping
    public List<User> getAllUsers(@RequestParam String role) {
        return userService.getAllUsers();
    }

    // GET USER BY ID (ALL ROLES)
    @GetMapping("/{id}")
    public User getUser(@PathVariable Long id,
                        @RequestParam String role) {
        return userService.getUserById(id);
    }

    // UPDATE USER (ADMIN ONLY)
    @PutMapping("/{id}")
    public User updateUser(@PathVariable Long id,
                           @RequestBody User user,
                           @RequestParam String role) {
        checkAdmin(role);
        return userService.updateUser(id, user);
    }

    // DELETE USER (ADMIN ONLY)
    @DeleteMapping("/{id}")
    public String deleteUser(@PathVariable Long id,
                             @RequestParam String role) {
        checkAdmin(role);
        userService.deleteUser(id);
        return "User deleted successfully";
    }

    // TOGGLE USER STATUS (ADMIN ONLY)
    @PatchMapping("/{id}/toggle")
    public User toggleUser(@PathVariable Long id,
                           @RequestParam String role) {
        checkAdmin(role);
        return userService.toggleUserStatus(id);
    }
}