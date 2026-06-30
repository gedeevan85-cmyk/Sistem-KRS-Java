/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import dao.LecturerDAO;
import java.util.ArrayList;
import model.Lecturer;
/**
 *
 * @author gedee
 */
public class LecturerController {
    private LecturerDAO lecturerDAO;

    public LecturerController() {

        lecturerDAO = new LecturerDAO();
    }

    public boolean save(Lecturer lecturer) {

        return lecturerDAO.save(lecturer);
    }

    public ArrayList<Lecturer> findAll() {

        return lecturerDAO.findAll();
    }

    public boolean update(Lecturer lecturer) {

        return lecturerDAO.update(lecturer);
    }

    public boolean delete(int lectureID) {

        return lecturerDAO.delete(lectureID);
    }

    public ArrayList<Lecturer> search(String keyword) {

        return lecturerDAO.search(keyword);
    }
    
    public int countAll() {

        return lecturerDAO.countAll();
    }
}
