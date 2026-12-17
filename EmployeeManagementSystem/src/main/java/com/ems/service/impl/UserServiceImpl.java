
package com.ems.service.impl;

import com.ems.dao.UserDAO;
import com.ems.dao.UserDAOImpl;
import com.ems.model.User;
import com.ems.service.UserService;

public class UserServiceImpl implements UserService {

    private UserDAO userDAO = new UserDAOImpl();

    @Override
    public User login(String email, String password) {

        if (email == null || email.trim().isEmpty()
                || password == null || password.isEmpty()) {

            return null;
        }

        return userDAO.login(email.trim(), password);
    }

    @Override
    public boolean register(User user) {

        if (user == null
                || user.getEmail() == null
                || user.getEmail().trim().isEmpty()
                || user.getPassword() == null
                || user.getPassword().trim().isEmpty()) {

            return false;
        }

        if (userDAO.emailExists(user.getEmail().trim())) {
            return false;
        }

        return userDAO.register(user);
    }

    @Override
    public boolean emailExists(String email) {

        if (email == null || email.trim().isEmpty()) {
            return false;
        }

        return userDAO.emailExists(email.trim());
    }

    @Override
    public User getUserById(int userId) {

        if (userId <= 0) {
            return null;
        }

        return userDAO.getUserById(userId);
    }

    @Override
    public boolean updatePassword(int userId, String newPassword) {

        if (userId <= 0 || newPassword == null
                || newPassword.trim().length() < 6) {

            return false;
        }

        return userDAO.updatePassword(userId, newPassword);
    }
}
