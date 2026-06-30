/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import config.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import model.User;
/**
 *
 * @author gedee
 */
public class AuthDAO {
    private Connection connection;

    public AuthDAO() {

        connection = DBConnection.getConnection();
    }
    
    public User findByEmail(String email) {

        String sql ="SELECT * FROM users " + "WHERE email = ?";

        try {

            PreparedStatement statement =  connection.prepareStatement(sql);

            statement.setString(1,email);

            ResultSet result = statement.executeQuery();

            if (result.next()) {

                User user = new User();

                user.setId(result.getInt("id"));

                user.setFirstName(
                        result.getString("first_name")
                );

                user.setLastName(
                        result.getString("last_name")
                );

                user.setEmail(
                        result.getString("email")
                );

                user.setCountry(
                        result.getString("country")
                );

                user.setPassword(
                        result.getString("password")
                );

                return user;

            }

        } catch (SQLException e) {

            e.printStackTrace();
        }

        return null;
    }
    
    
}
