package com.cred.demo.controller;

import com.cred.demo.model.User;
import com.cred.demo.repo.UserRepo;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api")
@CrossOrigin
public class UserController {
    private final UserRepo repo;

    public UserController(UserRepo repo) { this.repo = repo; }

    @PostMapping("/login")
    public Map<String, Object> login(@RequestBody Map<String, String> body) {
        String email = body.get("email");
        User user = repo.findByEmail(email)
                .orElseGet(() -> repo.save(new User(null, email, email.split("@")[0], 250)));
        Map<String, Object> res = new HashMap<>();
        res.put("name", user.getName());
        res.put("points", user.getPoints());
        return res;
    }

    @GetMapping("/points/{email}")
    public Map<String, Object> getPoints(@PathVariable String email) {
        Map<String, Object> res = new HashMap<>();
        Optional<User> u = repo.findByEmail(email);
        if(u.isPresent()) {
            res.put("points", u.get().getPoints());
            res.put("name", u.get().getName());
        } else {
            res.put("error", "not found");
        }
        return res;
    }
}
