package com.example.user.dao;

import com.example.user.dto.User;
import com.example.user.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.xml.transform.Result;
import java.util.List;
import java.util.Optional;

@Service
public class Dao {
    @Autowired
    private UserRepo userRepo;

    public User userSave(User user) {
        return userRepo.save(user);
    }

    public List<User> getAllUsers() {
        return userRepo.findAll();
    }

    public void deleteUser(int id) {
        Optional<User> result = userRepo.findById(id);
        if (result.isEmpty()) {
            throw new RuntimeException("User not found");
        } else {
            userRepo.deleteById(id);
        }

    }

    public User getUserById(int id) {
        Optional<User> result = userRepo.findById(id);
        if (result.isEmpty()) {
            throw new RuntimeException("User not found");
        }
        return result.get();
    }

    public String updateUser(User user) {

        Optional<User> result = userRepo.findById(user.getId());
        if (result.isEmpty()) {
            throw new RuntimeException("User not found");
        } else {
            User existingUser = result.get();
            existingUser.setName(user.getName());
            existingUser.setEmail(user.getEmail());
            userRepo.save(existingUser);
            return "User updated";
        }

    }
}

