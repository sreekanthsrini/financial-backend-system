package com.sreekanth.financebackend.service;

import com.sreekanth.financebackend.entity.User;
import com.sreekanth.financebackend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    // CREATE USER
    public User createUser(User user) {
        return userRepository.save(user);
    }

    // GET ALL USERS
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // GET USER BY ID
    public User getUserById(Long id) {
        return userRepository.findById(id).orElse(null);
    }

    // DELETE USER
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }


    public User updateUser(Long id, User updatedUser) {
    User user = userRepository.findById(id).orElse(null);

    if (user != null) {
        user.setName(updatedUser.getName());
        user.setEmail(updatedUser.getEmail());
        user.setRole(updatedUser.getRole());
        user.setActive(updatedUser.isActive());
        return userRepository.save(user);
    }

    return null;
}
public User toggleUserStatus(Long id) {
    User user = userRepository.findById(id).orElse(null);

    if (user != null) {
        user.setActive(!user.isActive());
        return userRepository.save(user);
    }

    return null;
}
}