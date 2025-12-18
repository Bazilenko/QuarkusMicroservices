package com.kifiukvasyl.BLL.DTOs;

public class UserCreateRequest {
    public String email;
    public String firstName;
    public String lastName;

    public UserCreateRequest(String email, String firstName, String lastName) {
        this.email = email;
        this.firstName = firstName;
        this.lastName = lastName;
    }
}
