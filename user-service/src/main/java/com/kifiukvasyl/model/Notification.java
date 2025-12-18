package com.kifiukvasyl.model;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.Entity;

import java.time.LocalDateTime;

@Entity
public class Notification extends PanacheEntity {
    public int userId;
    public String message;
    public LocalDateTime time;

    public static void add(int userId, String message) {
        Notification n = new Notification();
        n.userId = userId;
        n.message = message;
        n.time = LocalDateTime.now();
        n.persist();
    }
}
