package com.kifiukvasyl.model;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import java.util.Date;

@Entity
@Table(name="users")
public class User extends PanacheEntity {
    public String email;
    public String firstName;
    public String lastName;

    public User(){}
}