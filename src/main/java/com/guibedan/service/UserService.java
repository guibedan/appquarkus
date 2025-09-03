package com.guibedan.service;

import com.guibedan.controller.dto.UsernameDto;
import com.guibedan.entity.User;
import com.guibedan.exceptions.UserNotFoundException;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.List;
import java.util.UUID;

@ApplicationScoped
public class UserService {

    public void createUser(UsernameDto dto) {
        User user = new User();
        user.username = dto.username();
        User.persist(user);
    }

    public List<User> findAll(Integer page, Integer pageSize) {
        return User.findAll().page(page, pageSize).list();
    }

    public User findById(UUID id) {
        var user = User.findByIdOptional(id).orElseThrow(() -> new UserNotFoundException("user not found"));
        return (User) user;
    }

    public void updateUser(UUID id, UsernameDto user) {
        var optional = User.findByIdOptional(id);

        if (optional.isEmpty()) {
            throw new UserNotFoundException("user not found");
        }

        var userEntity = (User) optional.get();
        userEntity.username = user.username();
        User.persist(userEntity);
    }

    public void deleteUser(UUID id) {
        var user = User.findByIdOptional(id).orElseThrow(() -> new UserNotFoundException("user not found"));
        user.delete();
    }

}
