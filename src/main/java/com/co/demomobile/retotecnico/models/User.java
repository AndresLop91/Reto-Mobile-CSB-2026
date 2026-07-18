package com.co.demomobile.retotecnico.models;


import com.co.demomobile.retotecnico.models.builder.UserBuilder;

public class User {

    private final String username;
    private final String password;

    public User(UserBuilder builder) {
        this.username = builder.getUsername();
        this.password = builder.getPassword();
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }
}
