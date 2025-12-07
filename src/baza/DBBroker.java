/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package baza;

import java.sql.PreparedStatement;
import java.sql.*;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import model.Angazovanje;
import model.Predmet;
import model.Profesor;
import model.Zvanje;

/**
 *
 * @author Korisnik
 */
public class DBBroker {

    public boolean ubaciProfesora(Profesor p) {
        String upit = "INSERT INTO PROFESOR(IME,PREZIME,ZVANJE,EMAIL) VALUES (?,?,?,?)";

        try {
            PreparedStatement ps = Konekcija.getInstance().getConnection().prepareStatement(upit);
            ps.setString(1, p.getIme());
            ps.setString(2, p.getPrezime());
            ps.setString(3, p.getZvanje().name());
            ps.setString(4, p.getEmail());
            
            int rezultat = ps.executeUpdate();
            if(rezultat == 0) {
                return false;
            }
            Konekcija.getInstance().getConnection().commit();
            return true;
        } catch (SQLException ex) {
            Logger.getLogger(DBBroker.class.getName()).log(Level.SEVERE, null, ex);
            return false;
        }
        
        
    }
    

    public boolean unesiPredmet(Predmet pred) {
        String upit = "INSERT INTO PREDMET (NAZIV, KOD, ESPB) VALUES (?,?,?)";

        try {
            PreparedStatement ps = Konekcija.getInstance().getConnection().prepareStatement(upit);
            ps.setString(1, pred.getNaziv());
            ps.setString(2, pred.getKod());
            ps.setInt(3, pred.getEspb());
            
            int rez = ps.executeUpdate();
            if(rez == 0)
                return false;
            Konekcija.getInstance().getConnection().commit();
            return true;
            
        } catch (SQLException ex) {
            Logger.getLogger(DBBroker.class.getName()).log(Level.SEVERE, null, ex);
            return false;
        }
        

    }

    public List<Profesor> ucitajSveProfesore() {
        List<Profesor> lista = new ArrayList<>();
        String upit = "SELECT * FROM PROFESOR";
        try {
            Statement st = Konekcija.getInstance().getConnection().createStatement();
            ResultSet rs = st.executeQuery(upit);
            
            while(rs.next()) {
               int id = rs.getInt("id");
               String ime = rs.getString("ime");
               String prezime = rs.getString("prezime");
               String email = rs.getString("email");
               String zv = rs.getString("zvanje");
               Zvanje zvanje = Zvanje.valueOf(zv);
               
               Profesor p = new Profesor(id, ime, prezime, zvanje, email);
               lista.add(p);
            }
            
            return lista;
        } catch (SQLException ex) {
            Logger.getLogger(DBBroker.class.getName()).log(Level.SEVERE, null, ex);
        }
        return lista;
    }

    public boolean kreirajAngazovanje(Angazovanje a) {
        String upit = "INSERT INTO PROFPRED (PROFESOR_ID, PREDMET_ID) VALUES (?,?)";

        try {
            PreparedStatement ps = Konekcija.getInstance().getConnection().prepareStatement(upit);
            ps.setInt(1, a.getProfesor().getId());
            ps.setInt(2, a.getPredmet().getId());

            
            int rez = ps.executeUpdate();
            if(rez == 0)
                return false;
            Konekcija.getInstance().getConnection().commit();
            return true;
            
        } catch (SQLException ex) {
            Logger.getLogger(DBBroker.class.getName()).log(Level.SEVERE, null, ex);
            return false;
        }
        
        
    }
    public List<Predmet> ucitajSvePredmete() {
        List<Predmet> lista = new ArrayList<>();
        String upit = "SELECT * FROM PREDMET";
        try {
            Statement st = Konekcija.getInstance().getConnection().createStatement();
            ResultSet rs = st.executeQuery(upit);
            
            while(rs.next()) {
                int id = rs.getInt("id");
                String naziv = rs.getString("naziv");
                String kod = rs.getString("kod");
                int espb = rs.getInt("espb");
                
                Predmet p = new Predmet(id, naziv, kod, espb);
                lista.add(p);
            }
            
            return lista;
        } catch (SQLException ex) {
            Logger.getLogger(DBBroker.class.getName()).log(Level.SEVERE, null, ex);
        }
        return lista;
    }

    public List<Angazovanje> ucitajSvaAngazovanja(Profesor p) {
        
        List<Angazovanje> lista = new ArrayList<>();
        String upit =                     
            "SELECT P2.ID AS predmetId, P2.naziv, P2.kod, P2.espb " +
            "FROM PROFPRED P1 " +
            "JOIN PREDMET P2 ON P1.PREDMET_ID = P2.ID " +
            "WHERE P1.PROFESOR_ID = " + p.getId();
        try {
            Statement st = Konekcija.getInstance().getConnection().createStatement();
            ResultSet rs = st.executeQuery(upit);
            while (rs.next()) {
                int id = rs.getInt("predmetId");
                String naziv = rs.getString("naziv");
                String kod = rs.getString("kod");
                int espb = rs.getInt("espb");

                Predmet predmet = new Predmet(id, naziv, kod, espb);

                Angazovanje a = new Angazovanje(p, predmet);

                lista.add(a);
            }
            return lista;
        } catch (SQLException ex) {
            Logger.getLogger(DBBroker.class.getName()).log(Level.SEVERE, null, ex);
            return lista;
        }
        
    } 

    public boolean obrisiAngazovanje(Angazovanje a) {
        String upit = "DELETE FROM PROFPRED WHERE PROFESOR_ID = " + a.getProfesor().getId()+
                    " AND PREDMET_ID = "+ a.getPredmet().getId();
        System.out.println(upit);
        
        try {           
            Statement st = Konekcija.getInstance().getConnection().createStatement();
            int brojObrisanihRedova = st.executeUpdate(upit);
            
            if(brojObrisanihRedova > 0) {
                Konekcija.getInstance().getConnection().commit();
                return true;
            }
            return false;
        } catch (SQLException ex) {
            Logger.getLogger(DBBroker.class.getName()).log(Level.SEVERE, null, ex);
            return false;
        }
        
        
        
    }

    
    
}
