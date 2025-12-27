package com.examly.springapp.service;

import com.examly.springapp.model.User;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserServiceImpl implements UserService {


    private static final List<User> USERS = new ArrayList<>();
    private static long ID = 1;

    @Override
    public User addUser(User user) {
        user.setId(ID++);
        USERS.add(user);
        return user;
    }

    @Override
    public List<User> getAllUsers() {
        return USERS;
    }

    @Override
    public User getUserById(Long id) {
        for (User user : USERS) {
            if (user.getId().equals(id)) {
                return user;
            }
        }
        return null;
    }

    @Override
    public User updateUser(Long id, User updatedUser) {
        User existing = getUserById(id);
        if (existing != null) {
            existing.setName(updatedUser.getName());
            existing.setEmail(updatedUser.getEmail());
            existing.setRole(updatedUser.getRole());
        }
        return existing;
    }

    @Override
    public Page<User> getUsersByPage(int page, int size) {
        int start = Math.min(page * size, USERS.size());
        int end = Math.min(start + size, USERS.size());

        List<User> subList = USERS.subList(start, end);
        return new PageImpl<>(subList, PageRequest.of(page, size), USERS.size());
    }

    @Override
    public List<User> getUsersByRole(String role) {
        List<User> result = new ArrayList<>();
        for (User user : USERS) {
            if (user.getRole() != null &&
                user.getRole().equalsIgnoreCase(role)) {
                result.add(user);
            }
        }
        return result;
    }
}
