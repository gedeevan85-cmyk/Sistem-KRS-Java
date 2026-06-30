/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import config.DBConnection;
import java.sql.Connection;
import model.Lecturer;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.util.ArrayList;
/**
 *
 * @author gedee
 */
public class LecturerDAO {
    private Connection connection;

    public LecturerDAO() {

        connection = DBConnection.getConnection();

    }
    
    public boolean save(Lecturer lecturer) {

        String sql =
                "INSERT INTO lecturers "
                + "(name, cardID, nidn, expertise) "
                + "VALUES (?, ?, ?, ?)";

        try {

            PreparedStatement statement = connection.prepareStatement(sql);

            statement.setString(1,lecturer.getName());

            statement.setString(2,lecturer.getCardID());

            statement.setString(3,lecturer.getNidn());

            statement.setString(4,lecturer.getExpertise());

            int result = statement.executeUpdate();

            return result > 0;
        } 
        
        catch (SQLException e) {

            e.printStackTrace();

            return false;
        }
    }
    
    public ArrayList<Lecturer> findAll() {

        ArrayList<Lecturer> lecturers = new ArrayList<>();

        String sql = "SELECT * FROM lecturers";

        try {

            PreparedStatement statement = connection.prepareStatement(sql);

            ResultSet result = statement.executeQuery();

            while (result.next()) {

                Lecturer lecturer = new Lecturer();

                lecturer.setLectureID(result.getInt("lectureID"));

                lecturer.setName(result.getString("name"));

                lecturer.setCardID(result.getString("cardID"));

                lecturer.setNidn(result.getString("nidn"));

                lecturer.setExpertise(result.getString("expertise"));

                lecturers.add(lecturer);
            }
        }
        catch (SQLException e) {

            e.printStackTrace();
        }
        return lecturers;
    }

    public boolean update(Lecturer lecturer) {

        String sql =
                "UPDATE lecturers "
                + "SET name = ?, "
                + "cardID = ?, "
                + "nidn = ?, "
                + "expertise = ? "
                + "WHERE lectureID = ?";

        try {

            PreparedStatement statement = connection.prepareStatement(sql);

            statement.setString(1,lecturer.getName());

            statement.setString(2,lecturer.getCardID());

            statement.setString(3,lecturer.getNidn());

            statement.setString(4,lecturer.getExpertise());

            statement.setInt(5,lecturer.getLectureID());

            int result = statement.executeUpdate();

            return result > 0;
        } 
        catch (SQLException e) {

            e.printStackTrace();

            return false;
        }
    }

    public boolean delete(int lectureID) {

        String sql =
                "DELETE FROM lecturers "
                + "WHERE lectureID = ?";

        try {

            PreparedStatement statement = connection.prepareStatement(sql);

            statement.setInt(1,lectureID);

            int result = statement.executeUpdate();

            return result > 0;
        } 
        catch (SQLException e) {

            e.printStackTrace();

            return false;
        }
    }

    public ArrayList<Lecturer> search(String keyword) {

        ArrayList<Lecturer> lecturers = new ArrayList<>();

        String sql =
                "SELECT * FROM lecturers "
                + "WHERE name LIKE ? "
                + "OR nidn LIKE ?";

        try {

            PreparedStatement statement = connection.prepareStatement(sql);

            statement.setString(1,"%" + keyword + "%");

            statement.setString(2,"%" + keyword + "%");

            ResultSet result = statement.executeQuery();

            while (result.next()) {

                Lecturer lecturer = new Lecturer();

                lecturer.setLectureID(result.getInt("lectureID"));

                lecturer.setName(result.getString("name"));

                lecturer.setCardID(result.getString("cardID"));

                lecturer.setNidn(result.getString("nidn"));

                lecturer.setExpertise(result.getString("expertise"));

                lecturers.add(lecturer);
            }
        } 
        
        catch (SQLException e) {

            e.printStackTrace();
        }
        return lecturers;
    }
    
    public int countAll() {

        String sql = "SELECT COUNT(*) AS total FROM lecturers";

        try {

            PreparedStatement statement = connection.prepareStatement(sql);

            ResultSet result = statement.executeQuery();

            if (result.next()) {

                return result.getInt("total");
            }

        } catch (SQLException e) {

            e.printStackTrace();
        }

        return 0;

    }
}
