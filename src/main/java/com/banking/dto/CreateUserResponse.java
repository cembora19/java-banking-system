package com.banking.dto;

public class CreateUserResponse {

    private String id;
    private String name;

    public CreateUserResponse(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}