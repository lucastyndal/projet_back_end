/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;
import Entity.Commune;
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
public class CommuneDAO {
    private static PreparedStatement ps;
    private static ResultSet rs;
    public static void creer_Commune(Commune c) {
    try {

        rs = SQLite.getConnexion().query(
            "SELECT * FROM commune " +
            "WHERE code_commune='" + c.getcode_commune() + "'"
        );

        if (!rs.next()) {

            ps = SQLite.getConnexion().prepare(
                "INSERT OR IGNORE INTO commune " +
                "(code_commune, nom_commune, code_postal, code_departement) " +
                "VALUES (?, ?, ?, ?)"
            );

            ps.setString(1, c.getcode_commune());
            ps.setString(2, c.getnom_commune());
            ps.setString(3, c.getcode_postal());
            ps.setString(4, c.getcode_departement());

            ps.executeUpdate();

            Logger.getLogger(CommuneDAO.class.getName())
                    .log(Level.INFO, () -> "Requête création : " + c);
        }

    } catch (SQLException ex) {
        Logger.getLogger(CommuneDAO.class.getName())
                .log(Level.SEVERE, null, ex);
    }
}
}
