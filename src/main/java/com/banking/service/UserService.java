package com.banking.service;

import com.banking.dto.CreateUserResponse;
import com.banking.repository.UserJdbcRepository;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserJdbcRepository userRepo;

    public UserService(UserJdbcRepository userRepo) {
        this.userRepo = userRepo;
    }

    public CreateUserResponse createUser(String name) {

        try {
            String id = userRepo.addUser(name);

            return new CreateUserResponse(id, name);

        } catch (Exception e) {

            throw new RuntimeException(
                    "User olusturulamadi: " + e.getMessage());
        }
    }

    public void showAllUsers() {
        userRepo.showAllUsers();
    }

    public String findUserById(String id) {
        return userRepo.findUserById(id);
    }

    public String deleteUser(String id) {
        return userRepo.deleteUser(id);
    }

}