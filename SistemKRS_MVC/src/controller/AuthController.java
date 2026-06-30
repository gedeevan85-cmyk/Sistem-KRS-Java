/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import dao.AuthDAO;
import model.User;
import org.mindrot.jbcrypt.BCrypt;
/**
 *
 * @author gedee
 */
public class AuthController {
    private AuthDAO authDAO;

    public AuthController() {

        authDAO = new AuthDAO();
    }

    public User login(String email,String password) {

        User user = authDAO.findByEmail(email);

        if (user == null) {

            return null;
        }

        boolean valid =
                BCrypt.checkpw(
                        password,
                        user.getPassword()
                );

        if (valid) {

            return user;
        }

        return null;
    }
}
