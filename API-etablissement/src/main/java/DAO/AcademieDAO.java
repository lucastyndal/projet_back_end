/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import Entity.Academie;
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
public class AcademieDAO {
    private static PreparedStatement ps;
    private static ResultSet rs;
    
    public static void creer_Academie(Academie a){
        try{
            rs =SQLite.getConnexion().query(
            "SELECT * FROM Academie "
                    + "WHERE code_academie="+a.getcode_academie());
            
            if(!rs.next()){
                ps = SQLite.getConnexion().prepare(
                "INSERT OR IGNORE INTO Academie (code_academie,libelle_academie)"
                        + "VALUES (?,?)");
                ps.setString(1, a.getcode_academie());
                ps.setString(2, a.getlibelle_academie());
                ps.execute();
                Logger.getLogger(AcademieDAO.class.getName()).log(Level.INFO, () -> "Requête creation: "+a);
            }
        }
        catch(SQLException ex){
            System.getLogger(AcademieDAO.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }
}
