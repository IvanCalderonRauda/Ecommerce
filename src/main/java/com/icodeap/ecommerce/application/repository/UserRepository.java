package com.icodeap.ecommerce.application.repository;

import com.icodeap.ecommerce.domain.User;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository {
    Iterable<User> getUsers();
    User getUserById(Integer id);
    User saveUser(User user);
    void deleteUserById(Integer id);
}
