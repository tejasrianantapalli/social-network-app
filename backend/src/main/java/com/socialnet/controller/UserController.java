package com.socialnet.controller;

import com.socialnet.model.User;
import com.socialnet.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Set;

@RestController
@RequestMapping("/users")
@CrossOrigin(origins = "*")   // allows requests from Live Server (127.0.0.1:5500)
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // 🔹 Test endpoint
    @GetMapping("/hello")
    public String hello() {
        return "SocialNet backend is running!";
    }

    // 🔹 Register user (POST only)
    @PostMapping("/register")
    public User register(
            @RequestParam String username,
            @RequestParam String email) {

        return userService.registerUser(username, email);
    }

    // 🔹 Add friend
    @PostMapping("/{username}/add-friend/{friendUsername}")
    public void addFriend(
            @PathVariable String username,
            @PathVariable String friendUsername) {

        userService.addFriend(username, friendUsername);
    }

    // 🔹 Get friends of a user
    @GetMapping("/{username}/friends")
    public Set<String> getFriends(@PathVariable String username) {
        return userService.getFriends(username);
    }

    // 🔹 Get mutual friends
    @GetMapping("/mutual")
    public Set<String> mutualFriends(
            @RequestParam String u1,
            @RequestParam String u2) {

        return userService.getMutualFriends(u1, u2);
    }

    // 🔹 Get all users
    @GetMapping
    public List<User> allUsers() {
        return userService.getAllUsers();
    }
}
