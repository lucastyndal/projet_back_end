/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import Entity.Region;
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
public class RegionDAO {
     private static PreparedStatement ps;
     
     public static void creer_r(Region r){
         try{
            ResultSet rs=SQLite.getConnexion().query(
               "SELECT * FROM Region"
               + "WHERE code_region = "+r.getcode_region()+";"
            );
            
            if(!rs.next()){
                ps = SQLite.getConnexion().prepare(
                "INSERT INTO Departement (libelle_regin,code_region)"
                        + "VALUES (?,?)."
                );
                ps.setString(1, r.getlibelle_region());
                ps.setString(2, r.getcode_region());
                ps.execute();
                Logger.getLogger(DepartementDAO.class.getName()).log(Level.INFO, () -> "Requête creation: "+r);
            }
            
        } catch (SQLException ex) {
            System.getLogger(DepartementDAO.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
     }
}
