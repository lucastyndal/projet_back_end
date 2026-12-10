/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import Entity.Formations;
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
public class FormationDAO {
    
    private static PreparedStatement ps;
    private static ResultSet rs;
    
    public static void creer_Formations(Formations f) {
    try {

        rs = SQLite.getConnexion().query(
            "SELECT * FROM formations " +
            "WHERE uai='" + f.getuai() + "'"
        );

        if (!rs.next()) {

            ps = SQLite.getConnexion().prepare(
                "INSERT INTO formations (" +
                "uai, apprentissage, voie_generale," +
                "voie_technologique, voie_professionnelle," +
                "post_bac, segpa, greta" +
                ") VALUES (?, ?, ?, ?, ?, ?, ?, ?)"
            );

            ps.setString(1, f.getuai());
            ps.setString(2, f.getapprentissage());
            ps.setString(3, f.getvoie_generale());
            ps.setString(4, f.getvoie_technologique());
            ps.setString(5, f.getvoie_professionnelle());
            ps.setString(6, f.getpost_bac());
            ps.setString(7, f.getsegpa());
            ps.setString(8, f.getgreta());

            ps.executeUpdate();

            Logger.getLogger(FormationDAO.class.getName())
                    .log(Level.INFO, () -> "Requête création : " + f);
        }

    } catch (SQLException ex) {
        Logger.getLogger(FormationDAO.class.getName())
                .log(Level.SEVERE, null, ex);
    }
}
}
