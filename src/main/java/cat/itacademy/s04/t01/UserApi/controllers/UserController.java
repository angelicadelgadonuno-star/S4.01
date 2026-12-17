package cat.itacademy.s04.t01.UserApi.controllers;

import cat.itacademy.s04.t01.UserApi.models.CreateUserRequest;
import cat.itacademy.s04.t01.UserApi.models.User;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/users")
public class UserController {

    private final List<User> users = new ArrayList<>();

    @GetMapping
    public List<User> getUsers(@RequestParam(required = false) String name) {
        if (name == null || name.isBlank()) {
            return users;
        }
        String lower = name.toLowerCase();
        return users.stream()
                .filter(users -> users.name().toLowerCase().contains(lower))
                .toList();
    }

    @PostMapping
    public User createUser(@RequestBody CreateUserRequest request) {
        User newUser = new User(UUID.randomUUID(), request.name(), request.email());
        users.add(newUser);
        return newUser;
    }

    @GetMapping("/{id}")
    public User getUserById(@PathVariable UUID id) {
        return users.stream()
                .filter(user -> user.id().equals(id))
                .findFirst()
                .orElseThrow(() -> new UserNotFoundException(id.toString()));
    }
}