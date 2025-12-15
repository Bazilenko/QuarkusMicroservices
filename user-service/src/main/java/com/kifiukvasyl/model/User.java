package com.kifiukvasyl.model;

import java.util.Date;

public class User {
    public Long id;
    public String fullName;
    public String bio;
    public String avatarUrl;
    public String email;
    public String passwordHash;
    public Long roleId;
    public Date createadAt;

    public User(String fullName, String bio, String avatarUrl, String email, String passwordHash, Long roleId) {
        this.fullName = fullName;
        this.bio = bio;
        this.avatarUrl = avatarUrl;
        this.email = email;
        this.passwordHash = passwordHash;
        this.roleId = roleId;
        createadAt = new Date();
    }
}
