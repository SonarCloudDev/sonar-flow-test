package com.sonarflow.test;

import java.util.HashMap;
import java.util.Map;
import java.util.logging.Logger;

public class UserService {

    private static final Logger LOG = Logger.getLogger(UserService.class.getName());
    private final Map<String, User> users = new HashMap<>();

    public User createUser(String username, String email) {
        if (username == null || username.isBlank()) {
            throw new IllegalArgumentException("Username is required");
        }
        User user = new User(username, email);
        users.put(username, user);
        LOG.info("User created: " + username);
        return user;
    }

    public User getUser(String username) {
        return users.get(username);
    }

    public boolean deleteUser(String username) {
        User removed = users.remove(username);
        if (removed != null) {
            LOG.info("User deleted: " + username);
            return true;
        }
        return false;
    }

    public int userCount() {
        return users.size();
    }
}
