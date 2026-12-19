/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;
import Entity.Adresse;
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
public class AdresseDAO {
    private static PreparedStatement ps;
    private static ResultSet rs;
    
    
    public static int creer_Adresse(Adresse a) {
    try {


            ps = SQLite.getConnexion().prepare(
                "INSERT INTO adresse " +
                "(adresse_1, adresse_2, adresse_3, latitude, longitude, position, precision_localisation) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?)"
            );

            ps.setString(1, a.getadresse_1());
            ps.setString(2, a.getadresse_2());
            ps.setString(3, a.getadresse_3());
            ps.setDouble(4, a.getlatitude());
            ps.setDouble(5, a.getlongitude());
            ps.setString(6, a.getposition());
            ps.setString(7, a.getprecision_localisation());

            ps.executeUpdate();

            Logger.getLogger(AdresseDAO.class.getName())
                    .log(Level.INFO, () -> "Requête création : " + a);
        
            ps = SQLite.getConnexion().prepare(
            "SELECT id_adresse FROM adresse "
                    + "WHERE adresse_1 = ? AND  adresse_2 = ? AND adresse_3 = ? ");
            
            ps.setString(1, a.getadresse_1());
            ps.setString(2, a.getadresse_2());
            ps.setString(3, a.getadresse_3());
            
            rs = ps.executeQuery();
            if(rs.next()){
                return rs.getInt("id_adresse");
            }
            

    } catch (SQLException ex) {
        Logger.getLogger(AdresseDAO.class.getName())
                .log(Level.SEVERE, null, ex);
    }
    return -1;
}
}
