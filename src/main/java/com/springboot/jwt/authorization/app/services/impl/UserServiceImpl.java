package com.springboot.jwt.authorization.app.services.impl;

import com.springboot.jwt.authorization.app.models.Role;
import com.springboot.jwt.authorization.app.models.User;
import com.springboot.jwt.authorization.app.repositories.UserRepository;
import com.springboot.jwt.authorization.app.services.UserService;
import org.springframework.security.crypto.password.PasswordEncoder;

import javax.transaction.Transactional;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public User saveUser(User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRole(Role.USER);
        user.setCreateTime(LocalDateTime.now());

        return userRepository.save(user);
    }

    @Override
    public Optional<User> findUserByUsername(String username) {
        return userRepository.findUsername(username);
    }

    @Override
    @Transactional //transactional is required when executing an update/delete query.
    public void changeRole(Role role, String username) {
        userRepository.updateUserRole(username, role);
    }

    @Override
    public List<User> findAllUsers() {
        return userRepository.findAll();
    }
}
