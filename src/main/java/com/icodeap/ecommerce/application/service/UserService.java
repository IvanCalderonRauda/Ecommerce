package com.icodeap.ecommerce.application.service;

import com.icodeap.ecommerce.application.repository.UserRepository;
import com.icodeap.ecommerce.domain.User;

public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public Iterable<User> getUsers() {
        return userRepository.getUsers();
    }

    public User getUserById(Integer id) {
        return userRepository.getUserById(id);
    }

    public User findByUsername(String username) {
        return userRepository.findByUsername(username);
    }

    public User saveUser(User user) {
        return userRepository.saveUser(user);
    }

    public void deleteUserById(Integer id) {
        userRepository.deleteUserById(id);
    }
}
