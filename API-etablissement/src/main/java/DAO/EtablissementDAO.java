/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import DTO.EtablissementStat;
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
    
    private static Etablissement convertis() throws SQLException{
        String uai = rs.getString("uai");

        String nom_etablissement = rs.getString("nom_etablissement");
        String type_etablissement = rs.getString("type_etablissement");
        String statut_public_prive = rs.getString("statut_public_prive");

        String telephone = rs.getString("telephone");
        String fax = rs.getString("fax");
        String mail = rs.getString("mail");
        String web = rs.getString("web");

        String siren_siret = rs.getString("siren_siret");
        String ministre_tutelle = rs.getString("ministre_tutelle");

        int nombre_eleves =rs.getInt("nombre_eleves");

        String date_ouverture = rs.getString("date_ouverture");
        String date_maj_ligne = rs.getString("date_maj_ligne");

        int code_nature = rs.getInt("code_nature");
        String libelle_nature = rs.getString("libelle_nature");

        int id_adresse = rs.getInt("id_adresse");
        String code_commune = rs.getString("code_commune");
        String code_academie = rs.getString("code_academie");
                
        Etablissement e = new Etablissement(uai, nom_etablissement,
            type_etablissement, statut_public_prive,
            telephone, fax, mail, web,
            siren_siret, ministre_tutelle,
            nombre_eleves, date_ouverture,
            date_maj_ligne, code_nature,
            libelle_nature, id_adresse,
            code_commune, code_academie);
        
        return e;
    }
    
    public static void creer_Etablissement(Etablissement e, int id_adress) {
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

            ps.setInt(16, id_adress);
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
    
    public static Etablissement getpremier(){
        try {
            rs = SQLite.getConnexion().query(
                    "SELECT * FROM etablissement;");
            if(rs.next()){
                Etablissement e = new Etablissement();
                e.setnom_etablissement(rs.getString("nom_etablissement"));
                return e;
            }
        } catch (SQLException ex) {
            System.getLogger(EtablissementDAO.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return null;
    }
    
    public static int NbRessource(){
        try {
            rs = SQLite.getConnexion().query(
                    "SELECT COUNT(*) AS total FROM etablissement;");
            if(rs.next()){
               
                return rs.getInt("total");
            }
        } catch (SQLException ex) {
            System.getLogger(EtablissementDAO.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return -1;
    }
    
    public static void updateEleve(EtablissementStat e) {
        try {
            System.out.println("appel update");
            ps = SQLite.getConnexion().prepare(
                    "UPDATE etablissement "
                            + "SET nombre_eleves = ?, date_maj_ligne = ?, telephone = ?, fax = ?, mail = ?, web = ? "
                            + "WHERE uai= ?;");
            ps.setString( 7 , e.getuai());
            ps.setInt(1, e.getnombre_eleves());
            ps.setString(2, e.getdate_maj_ligne());
            ps.setString(3, e.gettelephone());
            ps.setString(4, e.getfax());
            ps.setString(5, e.getweb());
            ps.setString(6, e.getweb());
            
            ps.executeUpdate();
            
        } catch (SQLException ex) {
            System.getLogger(EtablissementDAO.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        
    }
    
    public static int deleteEtablissement(String uai){
        try {
            rs = SQLite.getConnexion().query(
                    "SELECT * FROM etablissement " +
                            "WHERE uai='" + uai+"';"
            );
            if (rs.next()) {
                int idAdress = rs.getInt("id_adresse");
                 ps = SQLite.getConnexion().prepare(
                "DELETE FROM etablissement WHERE uai = '"+uai+"';");
                 ps.executeUpdate();
                
                 ps = SQLite.getConnexion().prepare(
                "DELETE FROM sections WHERE uai = '"+uai+"';");
                 ps.executeUpdate();
                
                 ps = SQLite.getConnexion().prepare(
                "DELETE FROM adresse WHERE id_adresse = ?;");
                 ps.setInt(1, idAdress);
                 ps.executeUpdate();
                 
                ps = SQLite.getConnexion().prepare(
                "DELETE FROM caracteristiques WHERE uai = '"+uai+"';"); 
                ps.executeUpdate();
                
                ps = SQLite.getConnexion().prepare(
                "DELETE FROM formations WHERE uai = '"+uai+"';"); 
                ps.executeUpdate();
                
                return 1;
            }
            
        } catch (SQLException ex) {
            System.getLogger(EtablissementDAO.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            return -1;
        }
        return -1;
        
    }
    
    public static Etablissement[] etabissementparregion(String id){
        ArrayList<Etablissement> liste = new ArrayList<>();
        
        try {
            rs = SQLite.getConnexion().query(
                    "SELECT DISTINCT etablissement.* "
                    + "FROM etablissement "
                    + "INNER JOIN commune "
                    + "ON commune.code_commune = etablissement.code_commune "
                    + "INNER JOIN departement "
                    + "ON departement.code_departement = commune.code_departement "
                    + "INNER JOIN region "
                    + "ON region.code_region = departement.code_region "
                    + "WHERE region.code_region = "+id 
            );
            while(rs.next()){               
                Etablissement e = convertis();
                liste.add(e);
                
            }
        } catch (SQLException ex) {
            System.getLogger(EtablissementDAO.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return liste.toArray(new Etablissement[0]);
    }

    public static Etablissement getEtablissement(String id) {
        try {
            rs = SQLite.getConnexion().query(
                    "SELECT * FROM etablissement "
                            + "WHERE uai = '"+id+"';");
            if(rs.next()){
                Etablissement e = convertis();
                return e;
            }
        } catch (SQLException ex) {
            System.getLogger(EtablissementDAO.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            return null;
        }
        return null;
        
        }
}

