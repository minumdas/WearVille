package com.WearVille.demo.security;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import javax.annotation.PostConstruct;
import java.util.HashMap;
import java.util.Map;

@Service
public class UserService {

    private final Map<String, String> users = new HashMap<>();
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    @PostConstruct
    public void init() {
        // default user matching frontend hardcoded credentials
        users.put("admin", encoder.encode("12345"));
    }

    public boolean authenticate(String username, String rawPassword) {
        if (!users.containsKey(username)) return false;
        String hashed = users.get(username);
        return encoder.matches(rawPassword, hashed);
    }

}
