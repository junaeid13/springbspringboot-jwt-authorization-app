package com.springboot.jwt.authorization.app.services;

import com.springboot.jwt.authorization.app.models.Role;
import com.springboot.jwt.authorization.app.models.User;

import java.util.List;
import java.util.Optional;

public interface UserService {

    User saveUser(User user);

    Optional<User> findUserByUsername(String username);

    void changeRole(Role role, String username);

    List<User> findAllUsers();
}
