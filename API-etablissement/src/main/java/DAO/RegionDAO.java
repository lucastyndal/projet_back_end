/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import DTO.RegionStat;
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
     private static ResultSet rs;
     public static void creer_r(Region r){
         try{
            rs=SQLite.getConnexion().query(
               "SELECT * FROM Region "
               + "WHERE code_region = "+r.getcode_region()+";"
            );
            
            if(!rs.next()){
                ps = SQLite.getConnexion().prepare(
                "INSERT OR IGNORE INTO Region "
                        + "(libelle_region,code_region) "
                        + "VALUES (?,?);"
                );
                ps.setString(1, r.getlibelle_region());
                ps.setString(2, r.getcode_region());
                
                ps.executeUpdate();
                Logger.getLogger(DepartementDAO.class.getName()).log(Level.INFO, () -> "Requête creation: "+r);
            }
            
        } catch (SQLException ex) {
            System.getLogger(DepartementDAO.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
     }
     
     public static RegionStat EtudiantByRegion(String id){
        
         try {
             ps = SQLite.getConnexion().prepare(
                     "SELECT region.code_region, region.libelle_region, "
                             + "SUM(etablissement.nombre_eleves) as nbeleve "
                             + "FROM etablissement "
                             + "INNER JOIN commune "
                             + "ON commune.code_commune = etablissement.code_commune "
                             + "INNER JOIN departement "
                             + "ON departement.code_departement = commune.code_departement "
                             + "INNER JOIN region "
                             + "ON region.code_region = departement.code_region "
                             + "WHERE region.code_region = ? "
                             + "GROUP BY region.code_region;"
                             
             );
             ps.setString(1, id);
             rs = ps.executeQuery();
             
             if(rs.next()){
                 System.out.println("trouver");
                String code_region=rs.getString("code_region");
                String libelle_region=rs.getString("libelle_region");
                int nbeleve = rs.getInt("nbeleve");
                
                RegionStat r = new RegionStat(code_region, libelle_region);
                r.setnbEleve(nbeleve);
                
                return r;                
                
            }else throw new NotFoundException();
             
             
         } catch (SQLException ex) {
             System.getLogger(RegionDAO.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
         }
        
         return null;
     }
     
     public static RegionStat[] EtudiantByRegion(){
        
         List<RegionStat> list = new ArrayList<RegionStat>();
         
         try {
             ps = SQLite.getConnexion().prepare(
                     "SELECT region.code_region, region.libelle_region, "
                             + "SUM(etablissement.nombre_eleves) as nbeleve "
                             + "FROM etablissement "
                             + "INNER JOIN commune "
                             + "ON commune.code_commune = etablissement.code_commune "
                             + "INNER JOIN departement "
                             + "ON departement.code_departement = commune.code_departement "
                             + "INNER JOIN region "
                             + "ON region.code_region = departement.code_region "
                             + "GROUP BY region.code_region;"
                             
             );
             rs = ps.executeQuery();
             
             
            while(rs.next()){
                String code_region=rs.getString("code_region");
                String libelle_region=rs.getString("libelle_region");
                int nbeleve = rs.getInt("nbeleve");
                
                RegionStat r = new RegionStat(code_region, libelle_region);
                r.setnbEleve(nbeleve);
                list.add(r);
                
            }
                            
         } catch (SQLException ex) {
             System.getLogger(RegionDAO.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
         }
        
         return list.toArray(RegionStat[]::new);
     }
     
     public static Region[] getAllRegion(){
         List<Region> list = new ArrayList<Region>();
         try {
             ps = SQLite.getConnexion().prepare(
                     "SELECT * FROM Region");
             
             rs = ps.executeQuery();
             
             while(rs.next()){
                 String code_region=rs.getString("code_region");
                String libelle_region=rs.getString("libelle_region");
                
                Region r = new Region(code_region, libelle_region);
                list.add(r);
             }
         } catch (SQLException ex) {
             System.getLogger(RegionDAO.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
         }
        
         return list.toArray(Region[]::new);
         
     }
}
