package project.portfolio.controller;

import project.portfolio.model.User;
import project.portfolio.service.UserService;
import org.springframework.web.bind.annotation.*;
import lombok.AllArgsConstructor;
import java.util.List;
import java.util.Optional;

@AllArgsConstructor
@RestController
@RequestMapping("/api/users")
public class UserController {
    private UserService userService;

    @GetMapping
    public List<User> getAllUsers() { return userService.getAllUsers(); }

    @GetMapping("/{id}")
    public Optional<User> getUserById(@PathVariable String id) { return userService.getUserById(id); }

    @PostMapping
    public User createUser(@RequestBody User user) { return userService.createUser(user); }

    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable String id) { userService.deleteUser(id); }

    @PutMapping("/{id}")
    public User updateUser(@RequestBody User user, @PathVariable String id) { return userService.updateUser(user, id); }
}