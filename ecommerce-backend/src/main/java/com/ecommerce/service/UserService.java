package com.ecommerce.service;

import com.ecommerce.dao.UserDao;
import com.ecommerce.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserDao userDao;

    @Autowired
    public UserService(UserDao userDao) {
        this.userDao = userDao;
    }

    public User saveUser(User user) {
        return userDao.saveUser(user);
    }

    public User updateUser(Long id, User user) {
        User existingUser = userDao.findUserById(id);
        if(existingUser == null) {
            throw new RuntimeException("User not found with id: " + id);
        }
        existingUser.setEmail(user.getEmail());
        existingUser.setName(user.getName());
        return userDao.saveUser(existingUser);
    }

    public User getUserById(Long id) {
        User existingUser = userDao.findUserById(id);
        if(existingUser == null) {
            throw new RuntimeException("User not found with id: " + id);
        }
        return existingUser;
    }

    public List<User> getAllUsers() {
        return userDao.findAllUsers();
    }

    public Page<User> getUserByCriteria(String name, String email, Pageable pageable) {
        return userDao.findUserByCriteria(name, email, pageable);
    }
}
