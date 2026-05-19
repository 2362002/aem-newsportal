package com.yamuna.newsportal.core.services;

import com.yamuna.newsportal.core.models.User;

public interface UserService {

    boolean registerUser(User user);

    User loginUser(String email, String password);
}