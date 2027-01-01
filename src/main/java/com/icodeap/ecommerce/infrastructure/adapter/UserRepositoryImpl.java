package com.icodeap.ecommerce.infrastructure.adapter;

import com.icodeap.ecommerce.application.repository.UserRepository;
import com.icodeap.ecommerce.domain.User;
import com.icodeap.ecommerce.infrastructure.entity.UserEntity;
import com.icodeap.ecommerce.infrastructure.mapper.UserMapper;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class UserRepositoryImpl implements UserRepository {
    private final UserCrudRepository userCrudRepository;
    private final UserMapper userMapper;

    public UserRepositoryImpl(UserCrudRepository userCrudRepository, UserMapper userMapper) {
        this.userCrudRepository = userCrudRepository;
        this.userMapper = userMapper;
    }

    @Override
    public Iterable<User> getUsers() {
        List<UserEntity> userEntities = new ArrayList<>();
        userCrudRepository.findAll().forEach(userEntities::add);
        return userMapper.toUsers(userEntities);
    }

    @Override
    public User getUserById(Integer id) {
        return userMapper.toUser(userCrudRepository.findById(id).orElse(null));
    }

    @Override
    public User findByUsername(String username) {
        return userMapper.toUser(userCrudRepository.findByUsername(username));
    }

    @Override
    public User saveUser(User user) {
        return userMapper.toUser(userCrudRepository.save(userMapper.toUserEntity(user)));
    }

    @Override
    public void deleteUserById(Integer id) {
        userCrudRepository.deleteById(id);
    }
}
