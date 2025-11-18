package com.marta.store;

import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.Map;

@Repository
public class InMemoryUserExampleRepository implements UserExampleRepository {
    private final Map<String, UserExample> users = new HashMap<>();
    @Override
    public void save(UserExample userExample) {
        System.out.println("Saving user "+ userExample);
        users.put(userExample.getEmail(), userExample);
    }

    @Override
    public UserExample findByEmail(String email) {
        return users.getOrDefault(email, null);
    }
}
