package com.datingapp.user.dto;
public class UserProfileResponse {

    private String email;
    private String name;
    private Integer age;
    private String gender;
    private String bio;
    private String interests;
    private String location;

    // ✅ REQUIRED: No-args constructor
    public UserProfileResponse() {}

    // ✅ Constructor (you already use this)
    public UserProfileResponse(String email, String name, Integer age,
                               String gender, String bio,
                               String interests, String location) {
        this.email = email;
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.bio = bio;
        this.interests = interests;
        this.location = location;
    }

    // ✅ REQUIRED: Getters
    public String getEmail() { return email; }
    public String getName() { return name; }
    public Integer getAge() { return age; }
    public String getGender() { return gender; }
    public String getBio() { return bio; }
    public String getInterests() { return interests; }
    public String getLocation() { return location; }
}