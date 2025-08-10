package com.springboot.demo.controllers;

import com.springboot.demo.entities.User;
import com.springboot.demo.exceptions.ResourceNotFoundException;
import com.springboot.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserRepository userRepository;

    @GetMapping
    public List<User> getUsers(){
        return userRepository.findAll();
    }

    @PostMapping
    public User createUser(@RequestBody User user) {
        return userRepository.save(user);
    }

    @GetMapping("/{id}")
    public User getUserById(@PathVariable Long id){
        return userRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("Resource not found for the id : " + id));
    }

    @PutMapping("/{id}")
    public User updateUser(@RequestBody User user, @PathVariable Long id){
        User userData = userRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("User not found for id : " + id));
        userData.setName(user.getName());
        return userRepository.save(userData);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteUserById(@PathVariable Long id){
        User user = userRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("User not found for the id : " + id));
        userRepository.deleteById(id);
        return ResponseEntity.ok().build();
    }
}
