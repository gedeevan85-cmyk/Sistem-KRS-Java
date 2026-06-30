/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import config.DBConnection;
import java.sql.Connection;
import model.Student;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.util.ArrayList;
/**
 *
 * @author gedee
 */
public class StudentDAO {
    private Connection connection;

    public StudentDAO() {

        connection = DBConnection.getConnection();
    }
    
    public boolean save(Student student) {

        String sql =
                "INSERT INTO students "
                + "(cardID, NIM, name, studyProgram) "
                + "VALUES (?, ?, ?, ?)";

        try {

            PreparedStatement statement = connection.prepareStatement(sql);

            statement.setString(1,student.getCardID());

            statement.setString(2,student.getNim());

            statement.setString(3,student.getName());

            statement.setString(4,student.getStudyProgram());

            int result = statement.executeUpdate();

            return result > 0;
        } 
        
        catch (SQLException e) {

            e.printStackTrace();

            return false;
        }
    }
    
    public ArrayList<Student> findAll() {

        ArrayList<Student> students = new ArrayList<>();

        String sql = "SELECT * FROM students";

        try {

            PreparedStatement statement = connection.prepareStatement(sql);

            ResultSet result = statement.executeQuery();

            while (result.next()) {

                Student student = new Student();

                student.setStudentID(result.getInt("studentID"));

                student.setCardID(result.getString("cardID"));

                student.setNim(result.getString("NIM"));

                student.setName(result.getString("name"));

                student.setStudyProgram(result.getString("studyProgram"));

                students.add(student);
            }
        } 
        catch (SQLException e) {

            e.printStackTrace();
        }

        return students;
    }
    
    public boolean update(Student student) {

        String sql =
                "UPDATE students "
                + "SET cardID = ?, "
                + "NIM = ?, "
                + "name = ?, "
                + "studyProgram = ? "
                + "WHERE studentID = ?";

        try {

            PreparedStatement statement = connection.prepareStatement(sql);

            statement.setString(1,student.getCardID());

            statement.setString(2,student.getNim());

            statement.setString(3,student.getName());

            statement.setString(4,student.getStudyProgram());

            statement.setInt(5,student.getStudentID());

            int result = statement.executeUpdate();

            return result > 0;

        } 
        catch (SQLException e) {

            e.printStackTrace();

            return false;
        }
    }
    
    public boolean delete(int studentID) {

        String sql =
                "DELETE FROM students "
                + "WHERE studentID = ?";

        try {

            PreparedStatement statement = connection.prepareStatement(sql);

            statement.setInt(1,studentID);

            int result = statement.executeUpdate();

            return result > 0;
        } 
        catch (SQLException e) {

            e.printStackTrace();

            return false;
        }
    }
    
    public ArrayList<Student> search(String keyword) {

        ArrayList<Student> students = new ArrayList<>();

            String sql =
                    "SELECT * FROM students "
                    + "WHERE name LIKE ? "
                    + "OR NIM LIKE ?";

            try {

                PreparedStatement statement = connection.prepareStatement(sql);

                statement.setString(1, "%" + keyword + "%");

                statement.setString(2,"%" + keyword + "%");

                ResultSet result =  statement.executeQuery();

                while (result.next()) {

                    Student student = new Student();

                    student.setStudentID(result.getInt("studentID"));

                    student.setCardID(result.getString("cardID"));

                    student.setNim(result.getString("NIM"));

                    student.setName(result.getString("name"));

                    student.setStudyProgram(result.getString("studyProgram"));

                    students.add(student);
                }

            } catch (SQLException e) {

                e.printStackTrace();
            }
            
       return students;
    }
    
    public int countAll() {

        String sql = "SELECT COUNT(*) AS total FROM students";

        try {

            PreparedStatement statement = connection.prepareStatement(sql);

            ResultSet result =  statement.executeQuery();

            if (result.next()) {

                return result.getInt("total");
            }

        } catch (SQLException e) {

            e.printStackTrace();

        }

        return 0;

    }
}

