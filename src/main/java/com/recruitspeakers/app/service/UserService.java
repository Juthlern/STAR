package com.recruitspeakers.app.service;

import com.recruitspeakers.app.domain.User;
import com.recruitspeakers.app.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.stream.StreamSupport;

@Service
public class UserService {

    private final UserRepository repo;

    public UserService(UserRepository repo) {
        this.repo = repo;
    }

    public User createUser(String name, String email, String role, String bio) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name is required");
        }
        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("Email is required");
        }
        if (role == null || role.isBlank()) {
            role = "SPEAKER";
        }

        User user = new User(null, name, email, role, bio);
        return repo.save(user);
    }

    public User getUser(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new NoSuchElementException("User not found: " + id));
    }

    public List<User> getAll() {
        return StreamSupport.stream(repo.findAll().spliterator(), false)
                .toList();
    }
}