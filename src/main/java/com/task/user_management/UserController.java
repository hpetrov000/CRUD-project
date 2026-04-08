package com.task.user_management;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/users")
public class UserController {


    private UserRepository userRepository;

    public UserController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }


    @GetMapping
    public List<User> getUsers() {
        return userRepository.findAll();
    }

    @GetMapping("/{id}")
    public Optional<User> getUserById(@PathVariable Integer id) {
        return userRepository.findById(id);
    }

    @PostMapping
    public User createUser(@RequestBody User user) {
        return userRepository.save(user);
    }

    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable Integer id) {
        userRepository.deleteById(id);
    }

    @PutMapping("/{id}")
    public User updateUser(@RequestBody User updated, @PathVariable Integer id) {
        User user = userRepository.findById(id).orElseThrow();
        user.setFirstName(updated.getFirstName());
        user.setLastName(updated.getLastName());
        user.setUsername(updated.getUsername());
        user.setEmail(updated.getEmail());
        user.setPassword(updated.getPassword());
        user.setPhone(updated.getPhone());
        user.setAddress(updated.getAddress());
        user.setGender(updated.getGender());
        user.setBio(updated.getBio());
        user.setInterests(updated.getInterests());
        user.setEducationLevel(updated.getEducationLevel());
        user.setOccupation(updated.getOccupation());
        user.setNationality(updated.getNationality());
        user.setProfilePicUrl(updated.getProfilePicUrl());
        user.setSocialMediaLinks(updated.getSocialMediaLinks());
        user.setNationality(updated.getNationality());
        return userRepository.save(user);
    }

}
