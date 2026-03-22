package com.learninglog.learninglogl2c1.user.dao.interfaces;

import com.learninglog.learninglogl2c1.user.model.User;

import java.sql.SQLException;

public interface UserInterface {
    boolean registerUser(User user) throws SQLException, ClassNotFoundException;
    User loginUser(String email, String password);
}
