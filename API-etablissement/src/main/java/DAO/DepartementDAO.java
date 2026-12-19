/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import Entity.Departement;
import helper.SQLite;
import jakarta.ws.rs.NotFoundException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
/**
 *
 * @author TYNDAL Lucas
 */
public class DepartementDAO {
    private static PreparedStatement ps;
    
    public static Departement charger(String id_departement) {
        Departement d = null;
        try{
            ResultSet rs=SQLite.getConnexion().query(
               "SELECT * FROM Departement "
               + "WHERE code_departement = "+id_departement+";"
            );
            
            if(rs.next()){
                d = new Departement(rs.getString("code_region"), rs.getString("libelle_departement"), rs.getString("id_departement"));
            }
            
        } catch (SQLException ex) {
            System.getLogger(DepartementDAO.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return d;
    }
    
    public static void creer_d(Departement d){
        try{
            ResultSet rs=SQLite.getConnexion().query(
               "SELECT * FROM Departement "
               + "WHERE code_departement = "+d.getcode_departement()+";"
            );
            
            if(!rs.next()){
                ps = SQLite.getConnexion().prepare(
                "INSERT OR IGNORE INTO Departement (code_departement,libelle_departement,code_region) "
                        + "VALUES (?,?,?);"
                );
                ps.setString(1, d.getcode_departement());
                ps.setString(2, d.getlibelle_departement());
                ps.setString(3, d.getcode_region());
                ps.executeUpdate();
                Logger.getLogger(DepartementDAO.class.getName()).log(Level.INFO, () -> "Requête creation: "+d);
            }
            
        } catch (SQLException ex) {
            System.getLogger(DepartementDAO.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }
    
    public static Departement[] list_par_region(String code_region){
        List<Departement> liste=new ArrayList<Departement>();
        try{
            ps = SQLite.getConnexion().prepare(
            "SELECT * FROM Departement"
           + "WHERE code_region=?."
            );
            ps.setString(0, code_region);
            //execute la requete préparée
            ResultSet rs=ps.executeQuery();
            
            while(rs.next()){
                String region = rs.getString("code_region");
                String nom = rs.getString("libelle_departement");
                String departement = rs.getString("code_departement");
                Departement d = new Departement(departement, nom, region);
                
                liste.add(d);       
            }    
        } catch (SQLException ex) {
            System.getLogger(DepartementDAO.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return liste.toArray(Departement[]::new);
    }
}
