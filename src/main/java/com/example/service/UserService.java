package com.example.service;


import com.example.entities.User;

import java.util.List;
import java.util.Optional;

public interface UserService {

    void addUser(User user);
    void addMultipleUsers(List<User> user);

    List<User> getAllUsers();
    Optional<User> getUserById(int id);

    void updateUserById(int id, User user);
    void deleteUserById(int id);

}
