
package com.examly.springapp.service;

import com.examly.springapp.model.User;
import org.springframework.data.domain.Page;

import java.util.List;

public interface UserService {

    User addUser(User user);

    List<User> getAllUsers();

    User getUserById(Long id);

    User updateUser(Long id, User user);

    Page<User> getUsersByPage(int page, int size);

    List<User> getUsersByRole(String role);
}

