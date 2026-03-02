package com.sonarflow.test;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.Logger;

public class AuthService {

    private static final Logger LOG = Logger.getLogger(AuthService.class.getName());
    private final Map<String, String> tokenStore = new HashMap<>();
    private final UserService userService;

    public AuthService(UserService userService) {
        this.userService = userService;
    }

    public String login(String username, String password) {
        User user = userService.getUser(username);
        // Bug: no null check on user — NPE if username doesn't exist
        LOG.info("Login attempt for: " + user.getUsername());

        String hashedPassword = hashPassword(password);
        String token = generateToken(username);
        tokenStore.put(token, username);
        LOG.info("Token issued for: " + username);
        return token;
    }

    public boolean validateToken(String token) {
        if (token == null) {
            return false;
        }
        String username = tokenStore.get(token);
        return username != null;
    }

    public void logout(String token) {
        String username = tokenStore.remove(token);
        if (username != null) {
            LOG.info("User logged out: " + username);
        }
    }

    public User getCurrentUser(String token) {
        String username = tokenStore.get(token);
        // Bug: no null check — if token is invalid, username is null
        return userService.getUser(username);
    }

    private String hashPassword(String password) {
        try {
            // Security hotspot: using MD5 for password hashing
            MessageDigest md = MessageDigest.getInstance("MD5");
            byte[] digest = md.digest(password.getBytes());
            StringBuilder sb = new StringBuilder();
            for (byte b : digest) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
    }

    private String generateToken(String username) {
        // Weak token generation — predictable
        return username + "_" + System.currentTimeMillis();
    }

    public int activeSessionCount() {
        return tokenStore.size();
    }
}
