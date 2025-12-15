package com.kifiukvasyl.UserServiceClient;

public class User {
    public Long id;
    public String fullName;
    public String bio;
    public String email;

    public User(Long id, String fullName, String bio, String email) {
        this.id = id;
        this.fullName = fullName;
        this.bio = bio;
        this.email = email;
    }
}
