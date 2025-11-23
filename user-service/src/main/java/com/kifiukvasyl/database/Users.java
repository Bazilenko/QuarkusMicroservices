package com.kifiukvasyl.database;

import com.kifiukvasyl.model.User;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicLong;

@ApplicationScoped
public class Users {
    private List<User> users;
    public static final AtomicLong ids = new AtomicLong(0);

    @PostConstruct
    void initialize() {
        users = new CopyOnWriteArrayList<>();
        initialData();
    }

    public List<User> getCars() {
        return users;
    }

    private void initialData() {
        User u1 = new User("acav@gmail.com", "ahhahueghGHAU32", 1l);
        u1.id = ids.incrementAndGet();
        users.add(u1);
        User u2 = new User("petro@gmail.com", "H#Hhihh554klL", 1l);
        u2.id = ids.incrementAndGet();
        users.add(u2);
    }
}
