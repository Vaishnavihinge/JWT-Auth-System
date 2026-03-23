package com.auth_system.service;

import com.auth_system.entity.User;

public interface UserService {

    User findByUsername(String username);
}
