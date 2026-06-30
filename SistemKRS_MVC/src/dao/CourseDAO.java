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
import java.util.ArrayList;
import model.Course;
/**
 *
 * @author gedee
 */
public class CourseDAO {
    private Connection connection;

    public CourseDAO() {

        connection = DBConnection.getConnection();
    }

    public boolean save(Course course) {

        String sql =
                "INSERT INTO courses "
                + "(code, name, sks, semester) "
                + "VALUES (?, ?, ?, ?)";

        try {

            PreparedStatement statement = connection.prepareStatement(sql);

            statement.setString(1,course.getCode());

            statement.setString(2,course.getName());

            statement.setInt(3,course.getSks());

            statement.setInt(4,course.getSemester());

            int result = statement.executeUpdate();

            return result > 0;
        }
        catch (SQLException e) {

            e.printStackTrace();

            return false;
        }
    }

    public ArrayList<Course> findAll() {

        ArrayList<Course> courses = new ArrayList<>();

        String sql = "SELECT * FROM courses";

        try {

            PreparedStatement statement = connection.prepareStatement(sql);

            ResultSet result = statement.executeQuery();

            while (result.next()) {

                Course course = new Course();

                course.setCourseID(result.getInt("courseID"));

                course.setCode(result.getString("code"));

                course.setName(result.getString("name"));

                course.setSks(result.getInt("sks"));

                course.setSemester(result.getInt("semester"));

                courses.add(course);
            }
        } 
        catch (SQLException e) {

            e.printStackTrace();
        }
        return courses;
    }

    public boolean update(Course course) {

        String sql =
                "UPDATE courses "
                + "SET code = ?, "
                + "name = ?, "
                + "sks = ?, "
                + "semester = ? "
                + "WHERE courseID = ?";

        try {

            PreparedStatement statement = connection.prepareStatement(sql);

            statement.setString(1,course.getCode());

            statement.setString(2,course.getName());

            statement.setInt(3,course.getSks());

            statement.setInt(4,course.getSemester());

            statement.setInt(5,course.getCourseID());

            int result = statement.executeUpdate();

            return result > 0;
        }
        catch (SQLException e) {

            e.printStackTrace();

            return false;
        }
    }

    public boolean delete(int courseID) {

        String sql =
                "DELETE FROM courses "
                + "WHERE courseID = ?";

        try {

            PreparedStatement statement = connection.prepareStatement(sql);

            statement.setInt(1,courseID);

            int result = statement.executeUpdate();

            return result > 0;
        } 
        catch (SQLException e) {

            e.printStackTrace();

            return false;
        }
    }

    public ArrayList<Course> search(String keyword) {

        ArrayList<Course> courses = new ArrayList<>();

        String sql =
                "SELECT * FROM courses "
                + "WHERE code LIKE ? "
                + "OR name LIKE ?";

        try {

            PreparedStatement statement = connection.prepareStatement(sql);

            statement.setString(1,"%" + keyword + "%");

            statement.setString(2, "%" + keyword + "%");

            ResultSet result = statement.executeQuery();

            while (result.next()) {

                Course course = new Course();

                course.setCourseID(result.getInt("courseID"));

                course.setCode(result.getString("code"));

                course.setName(result.getString("name"));

                course.setSks(result.getInt("sks"));

                course.setSemester(result.getInt("semester"));

                courses.add(course);
            }
        } 
        catch (SQLException e) {

            e.printStackTrace();
        }
        return courses;
    }
    
    public int countAll() {

        String sql =
                "SELECT COUNT(*) AS total FROM courses";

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
