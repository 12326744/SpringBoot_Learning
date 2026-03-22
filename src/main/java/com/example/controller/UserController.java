package com.example.controller;

import com.example.entities.User;
import com.example.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api")
public class UserController {

    @Autowired
    private UserService userService;

    //add new User
    @PostMapping("/add")
    public ResponseEntity<String> createUser(@RequestBody User user){
        userService.addUser(user);
        return ResponseEntity.ok("user added successfully with id "+ user.getId());
    }

    //add multiple users
    @PostMapping("/addMultiple")
    public ResponseEntity<String> createMultipleUsers(@RequestBody List<User> user){
        userService.addMultipleUsers(user);
        return ResponseEntity.ok("User added successfully !!");
    }

    //get all users
    @GetMapping
    public List<User> getAllUsers(){
        return userService.getAllUsers();
    }

    //gwt user by id
    @GetMapping("/{id}")
    public Optional<User> getById(@PathVariable int id){
        return userService.getUserById(id);

    }





}
