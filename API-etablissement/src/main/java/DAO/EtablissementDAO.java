/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import Entity.Etablissement;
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
public class EtablissementDAO {
    private static PreparedStatement ps;
    private static ResultSet rs;
    
    public static void creer_Etablissement(Etablissement e) {
    try {

        rs = SQLite.getConnexion().query(
            "SELECT * FROM etablissement " +
            "WHERE uai='" + e.getuai() + "'"
        );

        if (!rs.next()) {

            ps = SQLite.getConnexion().prepare(
                "INSERT INTO etablissement (" +
                "uai, nom_etablissement, type_etablissement, statut_public_prive," +
                "telephone, fax, mail, web," +
                "siren_siret, ministre_tutelle," +
                "nombre_eleves, date_ouverture, date_maj_ligne," +
                "code_nature, libelle_nature," +
                "id_adresse, code_commune, code_academie" +
                ") VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)"
            );

            ps.setString(1, e.getuai());
            ps.setString(2, e.getnom_etablissement());
            ps.setString(3, e.gettype_etablissement());
            ps.setString(4, e.getstatut_public_prive());

            ps.setString(5, e.gettelephone());
            ps.setString(6, e.getfax());
            ps.setString(7, e.getmail());
            ps.setString(8, e.getweb());

            ps.setString(9, e.getsiren_siret());
            ps.setString(10, e.getministre_tutelle());

            ps.setInt(11, e.getnombre_eleves());

            ps.setString(12, e.getdate_ouverture());
            ps.setString(13, e.getdate_maj_ligne());

            ps.setInt(14, e.getcode_nature());
            ps.setString(15, e.getlibelle_nature());

            ps.setInt(16, e.getid_adresse());
            ps.setString(17, e.getcode_commune());
            ps.setString(18, e.getcode_academie());

            ps.executeUpdate();

            Logger.getLogger(EtablissementDAO.class.getName())
                    .log(Level.INFO, () -> "Requête création : " + e);
        }

    } catch (SQLException ex) {
        Logger.getLogger(EtablissementDAO.class.getName())
                .log(Level.SEVERE, null, ex);
    }
}
}
