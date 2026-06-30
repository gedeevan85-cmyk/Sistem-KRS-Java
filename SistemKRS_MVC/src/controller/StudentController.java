/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import dao.StudentDAO;
import java.util.ArrayList;
import model.Student;
/**
 *
 * @author gedee
 */
public class StudentController {   
    private StudentDAO studentDAO;

    public StudentController() {

        studentDAO = new StudentDAO();
    }
    
    public boolean save(Student student) {

        return studentDAO.save(student);
    }

    public ArrayList<Student> findAll() {

        return studentDAO.findAll();
    }

    public boolean update(Student student) {

        return studentDAO.update(student);
    }

    public boolean delete(int studentID) {

        return studentDAO.delete(studentID);
    }
    
    public ArrayList<Student> search(String keyword) {

        return studentDAO.search(keyword);
    }
    
    public int countAll() {

        return studentDAO.countAll();
    }
}
