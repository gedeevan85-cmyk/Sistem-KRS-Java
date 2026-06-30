/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import dao.KRSDAO;
import java.util.ArrayList;
import model.KRS;
/**
 *
 * @author gedee
 */
public class KRSController {
    private KRSDAO krsDAO;

    public KRSController() {

        krsDAO = new KRSDAO();
    }

    public boolean save(KRS krs) {

        return krsDAO.save(krs);
    }

    public ArrayList<KRS> findAll() {

        return krsDAO.findAll();
    }

    public boolean update(KRS krs) {

        return krsDAO.update(krs);
    }

    public boolean delete(int krsID) {

        return krsDAO.delete(krsID);
    }

    public ArrayList<KRS> search(String keyword) {

        return krsDAO.search(keyword);
    }
    
    public int countAll() {

        return krsDAO.countAll();
    }
}
