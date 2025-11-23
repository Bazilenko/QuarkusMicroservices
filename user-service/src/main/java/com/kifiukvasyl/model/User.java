package com.kifiukvasyl.model;

import java.util.Date;

public class User {
    public Long id;
    public String email;
    public String passwordHash;
    public Long roleId;
    public Date createadAt;

    public User(String email, String passwordHash, Long roleId) {
        this.email = email;
        this.passwordHash = passwordHash;
        this.roleId = roleId;
        createadAt = new Date();
    }
}
