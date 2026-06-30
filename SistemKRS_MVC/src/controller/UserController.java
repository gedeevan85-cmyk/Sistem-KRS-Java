/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import dao.UserDAO;
import java.util.ArrayList;
import model.User;
import org.mindrot.jbcrypt.BCrypt;
/**
 *
 * @author gedee
 */
public class UserController {
    private UserDAO userDAO;

    public UserController() {

        userDAO = new UserDAO();
    }
    
    public boolean save(User user) {
        
        user.setPassword(hashPassword(user.getPassword()));

        return userDAO.save(user);
    }

    public ArrayList<User> findAll() {

        return userDAO.findAll();
    }

    public boolean update(User user) {

        user.setPassword(hashPassword(user.getPassword()));

        return userDAO.save(user);
    }

    public boolean delete(int userID) {

        return userDAO.delete(userID);
    }
    
    public ArrayList<User> search(String keyword) {

        return userDAO.search(keyword);
    }
    
    private String hashPassword(String password) {

        return BCrypt.hashpw(password,BCrypt.gensalt());
    }
}
