/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.time.LocalDateTime;

/**
 *
 * @author gedee
 */
public class Student extends Person{
    private int studentID;
    private String nim;
    private String studyProgram;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    
    public Student() {

    }

    public Student(String cardID, String name, String nim, String studyProgram) {
        super(cardID, name);
        
        this.nim = nim;
        this.studyProgram = studyProgram;
    }

    public void setStudentID(int studentID) {
        this.studentID = studentID;
    }

    public void setNim(String nim) {
        this.nim = nim;
    }

    public void setStudyProgram(String studyProgram) {
        this.studyProgram = studyProgram;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public int getStudentID() {
        return studentID;
    }

    public String getNim() {
        return nim;
    }

    public String getStudyProgram() {
        return studyProgram;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
    
    @Override
    public String toString() {
        return nim + " - " + getName();
    }
}
