
package com.ems.service;

import com.ems.model.User;

public interface UserService {

    User login(String email, String password);

    boolean register(User user);

    boolean emailExists(String email);

    User getUserById(int userId);

    boolean updatePassword(int userId, String newPassword);
}
