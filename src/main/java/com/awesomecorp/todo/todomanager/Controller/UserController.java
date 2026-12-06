package com.awesomecorp.todo.todomanager.Controller;

import com.awesomecorp.todo.todomanager.Services.UserService;
import com.awesomecorp.todo.todomanager.entity.User;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/user")
    public User createUser(@RequestBody User user) {
        return userService.createUser(user);
    }

    @GetMapping("/user")
    public List<User> findAll() {
        return userService.getAllUsers();
    }

    @PutMapping("/user")
    public User updateUser(@RequestBody User user) {
        return userService.updateUser(user);
    }

    @DeleteMapping("/user")
    public User deleteUser(@RequestBody User user) {
        return userService.deleteUser(user);
    }
}
