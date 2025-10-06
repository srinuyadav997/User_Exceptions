package com.example.user.repo;

import com.example.user.dto.User;
import org.springframework.data.jpa.repository.JpaRepository;
public interface UserRepo extends JpaRepository<User, Integer> {
}
