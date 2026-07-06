package com.example.product_management.repository;

import com.example.product_management.model.User;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class UserRepository {

    private final List<User> users = new ArrayList<>();

    public UserRepository() {

        users.add(new User(1, "duong", "duong@gmail.com", "ADMIN"));
        users.add(new User(2, "nam", "nam@gmail.com", "USER"));
        users.add(new User(3, "linh", "linh@gmail.com", "USER"));

    }

    public List<User> findAll() {
        return users;
    }

}