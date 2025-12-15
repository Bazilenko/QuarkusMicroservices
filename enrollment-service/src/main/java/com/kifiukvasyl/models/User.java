package com.kifiukvasyl.models;

import java.util.Date;

public class User {
    public Long id;
    public String email;
    public String passwordHash;
    public Long roleId;
    public Date createdAt;

    public User(Long id, String email, String passwordHash, Long roleId) {
        this.id = id;
        this.email = email;
        this.passwordHash = passwordHash;
        this.roleId = roleId;
        this.createdAt = new Date(); // current date in base constructor
    }
}
