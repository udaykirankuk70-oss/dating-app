package com.datingapp.user.service;

import com.datingapp.user.dto.CreateProfileRequest;
import com.datingapp.user.dto.UpdateProfileRequest;
import com.datingapp.user.dto.UserProfileResponse;
import com.datingapp.user.entity.UserProfile;
import com.datingapp.user.repository.UserProfileRepository;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class UserService {

    private final UserProfileRepository repository;

    public UserService(UserProfileRepository repository) {
        this.repository = repository;
    }

    public String createProfile(String email, CreateProfileRequest req) {

        if (email == null || email.isEmpty()) {
            throw new RuntimeException("Email is required");
        }

        if (repository.findByAuthUserEmail(email).isPresent()) {
            throw new RuntimeException("Profile already exists");
        }

        if (req.getAge() != null && req.getAge() < 18) {
            throw new RuntimeException("Age must be >= 18");
        }

        UserProfile profile = new UserProfile();

        profile.setAuthUserEmail(email);
        profile.setName(req.getName());
        profile.setAge(req.getAge());
        profile.setGender(req.getGender());
        profile.setBio(req.getBio());
        profile.setInterests(req.getInterests());
        profile.setLocation(req.getLocation());

        profile.setCreatedAt(LocalDateTime.now());
        profile.setUpdatedAt(LocalDateTime.now());

        repository.save(profile);

        return "Profile created";
    }

    public UserProfileResponse getProfile(String email) {

        UserProfile p = repository.findByAuthUserEmail(email)
                .orElseThrow(() -> new RuntimeException("Profile not found"));

        return new UserProfileResponse(
                p.getAuthUserEmail(),
                p.getName(),
                p.getAge(),
                p.getGender(),
                p.getBio(),
                p.getInterests(),
                p.getLocation()
        );
    }

    public String updateProfile(String email, UpdateProfileRequest req) {

        UserProfile p = repository.findByAuthUserEmail(email)
                .orElseThrow(() -> new RuntimeException("Profile not found"));

        if (req.getAge() != null && req.getAge() < 18) {
            throw new RuntimeException("Age must be >= 18");
        }

        p.setName(req.getName());
        p.setAge(req.getAge());
        p.setGender(req.getGender());
        p.setBio(req.getBio());
        p.setInterests(req.getInterests());
        p.setLocation(req.getLocation());

        p.setUpdatedAt(LocalDateTime.now());

        repository.save(p);

        return "Profile updated";
    }
}