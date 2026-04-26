package com.datingapp.user.controller;

import com.datingapp.user.dto.*;
import com.datingapp.user.service.UserService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController {

    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    // TEMP: email passed manually (later from JWT)
    @PostMapping("/create")
    public String create(@RequestHeader("email") String email,
                         @RequestBody CreateProfileRequest req) {
        return service.createProfile(email, req);
    }

    @GetMapping("/me")
    public UserProfileResponse get(@RequestHeader("email") String email) {
        return service.getProfile(email);
    }

    @PutMapping("/update")
    public String update(@RequestHeader("email") String email,
                         @RequestBody UpdateProfileRequest req) {
        return service.updateProfile(email, req);
    }
}