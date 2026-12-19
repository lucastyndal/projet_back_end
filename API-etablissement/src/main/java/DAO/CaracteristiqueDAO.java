/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import Entity.Caracteristiques;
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
public class CaracteristiqueDAO {
    private static PreparedStatement ps;
    private static ResultSet rs;
    
    public static void creer_Caracteristiques(Caracteristiques c) {
    try {

        rs = SQLite.getConnexion().query(
            "SELECT * FROM caracteristiques " +
            "WHERE uai='" + c.getuai() + "'"
        );

        if (!rs.next()) {

            ps = SQLite.getConnexion().prepare(
                "INSERT OR IGNORE INTO caracteristiques (" +
                "uai, restauration, hebergement," +
                "ecole_maternelle, ecole_elementaire," +
                "lycee_agricole, lycee_militaire," +
                "lycee_des_metiers, multi_uai," +
                "rpi_concentre" +
                ") VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)"
            );

            ps.setString(1, c.getuai());
            ps.setBoolean(2, c.getrestauration());
            ps.setBoolean(3, c.gethebergement());
            ps.setBoolean(4, c.getecole_maternelle());
            ps.setBoolean(5, c.getecole_elementaire());
            ps.setBoolean(6, c.getlycee_agricole());
            ps.setBoolean(7, c.getlycee_militaire());
            ps.setBoolean(8, c.getlycee_des_metiers());
            ps.setBoolean(9, c.getmulti_uai());
            ps.setBoolean(10, c.getrpi_concentre());

            ps.executeUpdate();

            Logger.getLogger(CaracteristiqueDAO.class.getName())
                    .log(Level.INFO, () -> "Requête création : " + c);
        }

    } catch (SQLException ex) {
        Logger.getLogger(CaracteristiqueDAO.class.getName())
                .log(Level.SEVERE, null, ex);
    }
}
}
