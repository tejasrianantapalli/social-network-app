package com.socialnet.service;

import com.socialnet.model.User;
import org.springframework.stereotype.Service;
import java.util.*;


@Service
public class UserService {
    private Map<String, User> users = new HashMap<>();

    public User registerUser(String username, String email) {
        if (users.containsKey(username)) {
            throw new RuntimeException("User already exists");
        }
        User user = new User(username, email);
        users.put(username, user);
        return user;
    }

    public void addFriend(String username, String friendUsername) {
        User user = users.get(username);
        User friend = users.get(friendUsername);

        if (user == null) {
            throw new RuntimeException("User not found: " + username);
        }
        if (friend == null) {
            throw new RuntimeException("Friend not found: " + friendUsername);
        }
        if (username.equals(friendUsername)) {
            throw new RuntimeException("Cannot add yourself as friend");
        }

        user.addFriend(friendUsername);
        friend.addFriend(username);
    }

    public Set<String> getFriends(String username) {
        User user = users.get(username);
        if (user == null) {
            throw new RuntimeException("User not found");
        }
        return user.getFriends();
    }

    public Set<String> getMutualFriends(String username1, String username2) {
        User user1 = users.get(username1);
        User user2 = users.get(username2);

        if (user1 == null) {
            throw new RuntimeException("User not found: " + username1);
        }
        if (user2 == null) {
            throw new RuntimeException("User not found: " + username2);
        }

        Set<String> mutuals = new HashSet<>(user1.getFriends());
        mutuals.retainAll(user2.getFriends());
        return mutuals;
    }

    public List<User> getAllUsers() {
        return new ArrayList<>(users.values());
    }
}