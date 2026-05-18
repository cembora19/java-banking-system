package com.banking.repository;

import java.util.HashMap;

import com.banking.model.User;

public class UserInMemoryRepository {

    private HashMap<String, User> users = new HashMap<>();

    public void save(String id, User user) {
        users.put(id, user);
    }

    public User findById(String id) {
        return users.get(id);
    }

    public HashMap<String, User> findAll() {
        return users;
    }
}