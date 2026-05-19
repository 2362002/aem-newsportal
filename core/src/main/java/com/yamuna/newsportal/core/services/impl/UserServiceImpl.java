package com.yamuna.newsportal.core.services.impl;

import com.yamuna.newsportal.core.dao.UserDAO;
import com.yamuna.newsportal.core.dao.impl.UserDAOImpl;
import com.yamuna.newsportal.core.models.User;
import com.yamuna.newsportal.core.services.UserService;

public class UserServiceImpl implements UserService {

    private UserDAO userDAO = new UserDAOImpl();

    @Override
    public boolean registerUser(User user) {

        if (userDAO.emailExists(user.getEmail())) {
            return false;
        }

        return userDAO.registerUser(user);
    }

    @Override
    public User loginUser(String email, String password) {
        return userDAO.loginUser(email, password);
    }
}