package com.example.user.controller;

import com.example.user.dao.Dao;
import com.example.user.dto.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class UserCon {
    @Autowired
    private Dao dao;

    @PostMapping("/user")
    public ResponseEntity<User> userSave(@RequestBody User user) {
        return new ResponseEntity<User>(dao.userSave(user), HttpStatus.CREATED);
    }

    @GetMapping("/userGetAll")
    public ResponseEntity<List<User>> getAllUsers() {


        return ResponseEntity.ok(dao.getAllUsers());
    }

    @DeleteMapping("/deleteUser")
    public ResponseEntity< String> deleteUser(@RequestBody User user) {
        dao.deleteUser(user.getId());
        return ResponseEntity.ok("User deleted...!");
    }

    @GetMapping("/userGetById/{id}")
    public ResponseEntity<User> getById(@PathVariable int id) {

        return ResponseEntity.ok(dao.getUserById(id));
    }
    @PutMapping("/updateUser")
    public ResponseEntity<String> updateUser(@RequestBody User user) {

        return ResponseEntity.ok(dao.updateUser(user));
    }

}
