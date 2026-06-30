/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
/**
 *
 * @author gedee
 */
public class DBConnection {
     public static Connection getConnection() {

        Connection connection = null;

        try {

            connection = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/sistem_krs",
                    "root",
                    ""
            );

        } catch (SQLException e) {

            System.out.println("Koneksi database gagal!");
            e.printStackTrace();
        }

        return connection;

    }
}
