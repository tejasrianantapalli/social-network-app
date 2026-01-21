package com.socialnet.model;

import java.util.HashSet;
import java.util.Set;

public class User {
    private String username;
    private String email;
    private Set<String> friends;

    public User() {
        this.friends = new HashSet<>();
    }

    public User(String username, String email) {
        this.username = username;
        this.email = email;
        this.friends = new HashSet<>();
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Set<String> getFriends() {
        return friends;
    }

    public void setFriends(Set<String> friends) {
        this.friends = friends;
    }

    public void addFriend(String friendUsername) {
        this.friends.add(friendUsername);
    }
}
