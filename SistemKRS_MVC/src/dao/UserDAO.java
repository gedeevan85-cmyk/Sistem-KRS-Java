/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import config.DBConnection;
import java.sql.Connection;
import model.User;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.util.ArrayList;
/**
 *
 * @author gedee
 */
public class UserDAO {
    private Connection connection;

    public UserDAO() {

        connection = DBConnection.getConnection();

    }
    
    public boolean save(User user) {

        String sql =
            "INSERT INTO users "
            + "(first_name, last_name, email, country, password) "
            + "VALUES (?, ?, ?, ?, ?)";

        try {

            PreparedStatement statement =
                    connection.prepareStatement(sql);

            statement.setString(
                    1,
                    user.getFirstName()
            );

            statement.setString(
                    2,
                    user.getLastName()
            );

            statement.setString(
                    3,
                    user.getEmail()
            );

            statement.setString(
                    4,
                    user.getCountry()
            );
            
            statement.setString(
                    5,
                    user.getPassword()
            );

            int result = statement.executeUpdate();

            return result > 0;
        } 
        
        catch (SQLException e) {

            e.printStackTrace();

            return false;
        }
    }
    
    public ArrayList<User> findAll() {

        ArrayList<User> users = new ArrayList<>();

        String sql = "SELECT * FROM users";

        try {

            PreparedStatement statement = connection.prepareStatement(sql);

            ResultSet result = statement.executeQuery();

            while (result.next()) {

                User user = new User();

                user.setId(result.getInt("id"));

                user.setFirstName(result.getString("first_name"));

                user.setLastName(result.getString("last_name"));

                user.setEmail(result.getString("email"));

                user.setCountry(result.getString("country"));

                user.setPassword(result.getString("password"));

                users.add(user);
            }
        } 
        catch (SQLException e) {

            e.printStackTrace();
        }

        return users;
    }
    
    public boolean update(User user) {

        String sql =
            "UPDATE users "
            + "SET first_name = ?, "
            + "last_name = ?, "
            + "email = ?, "
            + "country = ?, "
            + "password = ? "
            + "WHERE id = ?";

        try {

            PreparedStatement statement = connection.prepareStatement(sql);

            statement.setString(1,user.getFirstName());

            statement.setString(2,user.getLastName());

            statement.setString(3,user.getEmail());

            statement.setString(4,user.getCountry());

            statement.setString(5,user.getPassword());

            statement.setInt(6,user.getId());

            int result = statement.executeUpdate();

            return result > 0;
        } 
        catch (SQLException e) {

            e.printStackTrace();

            return false;
        }
    }
    
    public boolean delete(int userID) {

        String sql ="DELETE FROM users " + "WHERE id = ?";

        try {

            PreparedStatement statement = connection.prepareStatement(sql);

            statement.setInt(1,userID);

            int result = statement.executeUpdate();

            return result > 0;
        } 
        catch (SQLException e) {

            e.printStackTrace();

            return false;
        }
    }
    
    public ArrayList<User> search(String keyword) {

    ArrayList<User> users = new ArrayList<>();

        String sql =
            "SELECT * FROM users "
            + "WHERE first_name LIKE ? "
            + "OR last_name LIKE ? "
            + "OR email LIKE ?";

        try {

            PreparedStatement statement = connection.prepareStatement(sql);

            statement.setString(1,"%" + keyword + "%"
                );

                statement.setString(2,"%" + keyword + "%");

                statement.setString(3,"%" + keyword + "%");

            ResultSet result = statement.executeQuery();

            while (result.next()) {

                User user = new User();

                user.setId(result.getInt("id"));

                user.setFirstName(result.getString("first_name"));

                user.setLastName(result.getString("last_name"));

                user.setEmail(result.getString("email"));

                user.setCountry(result.getString("country"));

                user.setPassword(result.getString("password"));

                users.add(user);
            }
        } catch (SQLException e) {

            e.printStackTrace();
        }

        return users;

    }
}
