package com.project.onlinepaymentsplitter.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project.onlinepaymentsplitter.entity.User;
import com.project.onlinepaymentsplitter.repository.UserRepository;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public List<User> fetchUserDetails() {
        return userRepository.findAll();
    }

    public User insertUserDetails(User data) {
        data.setUserId(0); // Let DB auto-generate
        data.setVersion(null);
        return userRepository.save(data);
    }

    public String deleteUserData(int userId) {
        if (userRepository.existsById(userId)) {
            userRepository.deleteById(userId);
            return "Data deleted successfully";
        } else {
            return "Data not found";
        }
    }

    public String updateUserData(int userId, User data) {
        if (userRepository.existsById(userId)) {
            User existingUser = userRepository.findById(userId).get();
            existingUser.setName(data.getName());
            existingUser.setEmail(data.getEmail());
            existingUser.setPhone(data.getPhone());
            existingUser.setAddress(data.getAddress());
            existingUser.setAge(data.getAge());
            existingUser.setActive(data.getActive());
            existingUser.setPasswordHash(data.getPasswordHash());
            existingUser.setRole(data.getRole());
            userRepository.save(existingUser);
            return "Data updated successfully";
        } else {
            return "Data not found";
        }
    }

    public User findByEmail(String email) {
        return userRepository.findByEmail(email);
    }
}
