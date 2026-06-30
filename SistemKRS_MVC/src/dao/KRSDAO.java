/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import config.DBConnection;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import model.KRS;
/**
 *
 * @author gedee
 */
public class KRSDAO {
     private Connection connection;

    public KRSDAO() {

        connection = DBConnection.getConnection();

    }

    public boolean save(KRS krs) {

        String sql =
                "INSERT INTO krs "
                + "(code, nim, nidn, semester, score, grade) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        try {

            PreparedStatement statement = connection.prepareStatement(sql);

            statement.setString(1, krs.getCode());
            statement.setString(2, krs.getNim());
            statement.setString(3, krs.getNidn());
            statement.setInt(4, krs.getSemester());
            statement.setBigDecimal(5, krs.getScore());
            statement.setString(6, krs.getGrade());

            int result = statement.executeUpdate();

            return result > 0;

        } catch (SQLException e) {

            e.printStackTrace();

            return false;
        }
    }

    public ArrayList<KRS> findAll() {

        ArrayList<KRS> list = new ArrayList<>();

        String sql = "SELECT * FROM krs";

        try {

            PreparedStatement statement = connection.prepareStatement(sql);

            ResultSet result =  statement.executeQuery();

            while (result.next()) {

                KRS krs = new KRS();

                krs.setKrsID(result.getInt("krsID"));

                krs.setCode(result.getString("code"));

                krs.setNim(result.getString("nim"));

                krs.setNidn(result.getString("nidn"));

                krs.setSemester(result.getInt("semester"));

                krs.setScore(result.getBigDecimal("score"));

                krs.setGrade(result.getString("grade"));

                list.add(krs);
            }

        } catch (SQLException e) {

            e.printStackTrace();
        }

        return list;
    }

    public boolean update(KRS krs) {

        String sql =
                "UPDATE krs "
                + "SET code = ?, "
                + "nim = ?, "
                + "nidn = ?, "
                + "semester = ?, "
                + "score = ?, "
                + "grade = ? "
                + "WHERE krsID = ?";

        try {

            PreparedStatement statement = connection.prepareStatement(sql);

            statement.setString(1, krs.getCode());
            statement.setString(2, krs.getNim());
            statement.setString(3, krs.getNidn());
            statement.setInt(4, krs.getSemester());
            statement.setBigDecimal(5, krs.getScore());
            statement.setString(6, krs.getGrade());
            statement.setInt(7, krs.getKrsID());

            int result = statement.executeUpdate();

            return result > 0;

        } catch (SQLException e) {

            e.printStackTrace();

            return false;
        }
    }

    public boolean delete(int krsID) {

        String sql = "DELETE FROM krs " + "WHERE krsID = ?";

        try {

            PreparedStatement statement = connection.prepareStatement(sql);

            statement.setInt(1,krsID);

            int result = statement.executeUpdate();

            return result > 0;

        } catch (SQLException e) {

            e.printStackTrace();

            return false;
        }
    }

    public ArrayList<KRS> search(String keyword) {

        ArrayList<KRS> list = new ArrayList<>();

        String sql =
                "SELECT * FROM krs "
                + "WHERE nim LIKE ? "
                + "OR code LIKE ? "
                + "OR nidn LIKE ?";

        try {

            PreparedStatement statement = connection.prepareStatement(sql);

            statement.setString(1,"%" + keyword + "%");

            statement.setString(2,"%" + keyword + "%");

            statement.setString(3,"%" + keyword + "%");

            ResultSet result = statement.executeQuery();

            while (result.next()) {

                KRS krs = new KRS();

                krs.setKrsID(result.getInt("krsID"));
                krs.setCode(result.getString("code"));
                krs.setNim(result.getString("nim"));
                krs.setNidn(result.getString("nidn"));
                krs.setSemester(result.getInt("semester"));
                krs.setScore(result.getBigDecimal("score"));
                krs.setGrade(result.getString("grade"));

                list.add(krs);
            }

        } catch (SQLException e) {

            e.printStackTrace();
        }

        return list;
    }
    
    public int countAll() {

        String sql = "SELECT COUNT(*) AS total FROM krs";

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
