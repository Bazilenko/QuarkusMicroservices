package com.kifiukvasyl.model;

public class UserProfile {
    public Long id;
    public Long userId;
    public String fullName;
    public String bio;
    public String avatarUrl;

    public UserProfile(Long userId, String fullName, String bio, String avatarUrl) {
        this.userId = userId;
        this.fullName = fullName;
        this.bio = bio;
        this.avatarUrl = avatarUrl;
    }
}
