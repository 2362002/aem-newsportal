package com.yamuna.newsportal.core.dao;

import com.yamuna.newsportal.core.models.User;

public interface UserDAO {

    boolean registerUser(User user);

    User loginUser(String email, String password);

    boolean emailExists(String email);
}
