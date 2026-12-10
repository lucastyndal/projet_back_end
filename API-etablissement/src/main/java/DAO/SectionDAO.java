/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import Entity.Sections;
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
public class SectionDAO {
    
    private static PreparedStatement ps;
    private static ResultSet rs;
    
    public static void creer_Sections(Sections s) {
    try {

        rs = SQLite.getConnexion().query(
            "SELECT * FROM sections " +
            "WHERE uai='" + s.getuai() + "'"
        );

        if (!rs.next()) {

            ps = SQLite.getConnexion().prepare(
                "INSERT INTO sections (" +
                "uai, section_arts, section_cinema, section_sport," +
                "section_theatre, section_europeenne, section_internationale" +
                ") VALUES (?, ?, ?, ?, ?, ?, ?)"
            );

            ps.setString(1, s.getuai());
            ps.setString(2, s.getsection_arts());
            ps.setString(3, s.getsection_cinema());
            ps.setString(4, s.getsection_sport());
            ps.setString(5, s.getsection_theatre());
            ps.setString(6, s.getsection_europeenne());
            ps.setString(7, s.getsection_internationale());

            ps.executeUpdate();

            Logger.getLogger(SectionDAO.class.getName())
                    .log(Level.INFO, () -> "Requête création : " + s);
        }

    } catch (SQLException ex) {
        Logger.getLogger(SectionDAO.class.getName())
                .log(Level.SEVERE, null, ex);
    }
}
}
