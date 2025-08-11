package com.library.LibraryManagement.Service;

import com.library.LibraryManagement.Entity.User;
import com.library.LibraryManagement.Repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // All users
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // Add new user
    public User addUser(User user) {
        return userRepository.save(user);
    }

    // Delete user
    public String deleteUser(Long id) {
        userRepository.deleteById(id);
        return "User deleted successfully!";
    }
}
