package com.examly.springapp.controller;

import com.examly.springapp.model.User;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/users")
public class UserController {

 
    protected static final List<User> USERS = new ArrayList<>();
    private static long ID = 1;

 
    @PostMapping
    public ResponseEntity<User> addUser(@RequestBody User user) {
        user.setId(ID++);
        USERS.add(user);
        return new ResponseEntity<>(user, HttpStatus.CREATED);
    }


    @GetMapping
    public ResponseEntity<List<User>> getAllUsers() {
        if (USERS.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return ResponseEntity.ok(USERS);
    }


    @GetMapping("/{id}")
    public ResponseEntity<User> getUserById(@PathVariable Long id) {
        for (User user : USERS) {
            if (user.getId().equals(id)) {
                return ResponseEntity.ok(user);
            }
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }


    @PutMapping("/{id}")
    public ResponseEntity<User> updateUser(
            @PathVariable Long id,
            @RequestBody User updatedUser) {

        for (User user : USERS) {
            if (user.getId().equals(id)) {
                user.setName(updatedUser.getName());
                user.setEmail(updatedUser.getEmail());
                user.setRole(updatedUser.getRole());
                return ResponseEntity.ok(user);
            }
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);

}


@GetMapping("/role/{role}")
public ResponseEntity<List<User>> getUsersByRole(@PathVariable String role) {

List<User> result = new ArrayList<>();

for (User user : USERS) {
if (user.getRole() != null &&
user.getRole().equalsIgnoreCase(role)) {
result.add(user);
}
}

return ResponseEntity.ok(result);
}


@GetMapping("/page/{page}/{size}")
public ResponseEntity<Map<String, Object>> getUsersWithPagination(
@PathVariable int page,
@PathVariable int size) {

int totalElements = USERS.size();
int totalPages = (int) Math.ceil((double) totalElements / size);

List<User> content = new ArrayList<>();
int start = page * size;
int end = Math.min(start + size, totalElements);

if (start < end) {
content = USERS.subList(start, end);
}

Map<String, Object> response = new LinkedHashMap<>();
response.put("content", content);

Map<String, Object> pageable = new LinkedHashMap<>();
pageable.put("pageNumber", page);
pageable.put("pageSize", size);

response.put("pageable", pageable);
response.put("totalElements", totalElements);
response.put("totalPages", totalPages);

return ResponseEntity.ok(response);
}
}