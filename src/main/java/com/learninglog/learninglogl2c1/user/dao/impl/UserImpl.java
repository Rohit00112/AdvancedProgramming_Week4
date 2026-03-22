package com.learninglog.learninglogl2c1.user.dao.impl;

import com.learninglog.learninglogl2c1.user.dao.interfaces.UserInterface;
import com.learninglog.learninglogl2c1.user.model.User;
import com.learninglog.learninglogl2c1.util.DBConnection;
import com.learninglog.learninglogl2c1.util.query.user.UserQuery;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class UserImpl implements UserInterface {
    @Override
    public boolean registerUser(User user) throws SQLException, ClassNotFoundException {
        Connection conn = DBConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(UserQuery.INSERT_USER);
        ps.setString(1,user.getUsername());
        ps.setString(2,user.getEmail());
        ps.setString(3,user.getPassword());
        int rowsAffected = ps.executeUpdate();
        ps.close();
        conn.close();
        return rowsAffected > 0;
    }

    @Override
    public User loginUser(String email, String password) {
        return null;
    }
}
