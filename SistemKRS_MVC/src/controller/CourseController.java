/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import dao.CourseDAO;
import java.util.ArrayList;
import model.Course;
/**
 *
 * @author gedee
 */
public class CourseController {
    private CourseDAO courseDAO;

    public CourseController() {

        courseDAO = new CourseDAO();
    }

    public boolean save(Course course) {

        return courseDAO.save(course);
    }

    public ArrayList<Course> findAll() {

        return courseDAO.findAll();
    }

    public boolean update(Course course) {

        return courseDAO.update(course);
    }

    public boolean delete(int courseID) {

        return courseDAO.delete(courseID);
    }

    public ArrayList<Course> search(String keyword) {

        return courseDAO.search(keyword);
    }
    
    public int countAll() {

        return courseDAO.countAll();

    }
}
