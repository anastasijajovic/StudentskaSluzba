/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import baza.DBBroker;
import java.util.ArrayList;
import java.util.List;
import model.Angazovanje;
import model.Predmet;
import model.Profesor;
import model.Radnik;

/**
 *
 * @author Korisnik
 */
public class Controller {
    private static Controller instance;
    private DBBroker dbb;
    private List<Radnik> sviRadnici;
    private Radnik ulogovaniRadnik;

    private Controller() {
        sviRadnici = new ArrayList<>();
        Radnik r1 = new Radnik(0, "anastasija", "jovic", "anastasija@gmail.com", "anastasija");
        Radnik r2 = new Radnik(0, "luka", "trajkovic", "luka@gmail.com", "luka");
        Radnik r3 = new Radnik(0, "una", "teofilovic", "una@gmail.com", "una");
        sviRadnici.add(r1);
        sviRadnici.add(r2);
        sviRadnici.add(r3);


        
        dbb = new DBBroker();
       
    }

    public static Controller getInstance() {
        if(instance == null)
            instance = new Controller();
        return instance;
    }

    public boolean ulogujRadnika(Radnik r) {
       if(sviRadnici.contains(r)) {
           for (Radnik radnik : sviRadnici) {
               if(radnik.equals(r)) {
                   ulogovaniRadnik = radnik;
               }
           }
           return true;
       }
       
       return false;
    }

    public Radnik getUlogovaniRadnik() {
        return ulogovaniRadnik;
    }

    public boolean ubaciProfesora(Profesor p) {
        return dbb.ubaciProfesora(p);
    }

    public boolean unesiPredmet(Predmet pred) {
        return dbb.unesiPredmet(pred);
    }

    public List<Profesor> ucitajSveProfesore() {
        return dbb.ucitajSveProfesore();
    }

    public List<Predmet> ucitajSvePredmete() {
        return dbb.ucitajSvePredmete();
    }

    public boolean kreirajAngazovanje(Angazovanje a) {
        return dbb.kreirajAngazovanje(a);
    }

    public List<Angazovanje> ucitajSvaAngazovanja(Profesor p) {
        return dbb.ucitajSvaAngazovanja(p);
    }

    public boolean obrisiAngazovanje(Angazovanje a) {
        return dbb.obrisiAngazovanje(a);
    }

    

    
    
    
    
}
