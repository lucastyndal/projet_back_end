/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package helper;


import java.net.URISyntaxException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;


/**
 *
 * @author TYNDAL Lucas
 */
public class SQLite {
     //chargement du driver
    static{
        try { 
            Class.forName("org.sqlite.JDBC");
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(SQLite.class.getName()).log(Level.SEVERE, null, ex);
        }
         System.out.println("Driver chargé correctement" );
    }    
    private final String db_name = "/BDD/etablissement.db";
    private static SQLite _instance;
    private Connection connexion;
    
    //constructeur privé
    private SQLite() throws SQLException{
        System.out.println("BDD chargé ");
        String chemin= null;
        try {
            chemin = this.getClass().getResource(this.db_name).toURI().getPath();
        } catch (URISyntaxException ex) {
            System.out.println("BDD non trouvé "+this.db_name);
            System.getLogger(SQLite.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        this.connexion=DriverManager.getConnection("jdbc:sqlite:"+chemin);            
    }
    
    //crée et/ou récupère l'instance unique
    public static SQLite getConnexion() throws SQLException{
        if (_instance == null){               
            _instance=new SQLite();    
            Logger.getLogger(SQLite.class.getName()).log(Level.INFO, "Helper SQLite créé");
        }                    
        return _instance;
    }
    
    //exécute une requete 
    public ResultSet query(String sql) throws SQLException{
            Logger.getLogger(SQLite.class.getName()).log(Level.INFO, sql);
            Statement statement= connexion.createStatement();
            if(sql.startsWith("SELECT")){
                ResultSet executeQuery=statement.executeQuery(sql);
                return executeQuery;
            }
            //UPDATE, INSERT, DELETE : pas de retour
            statement.executeUpdate(sql);
            return null;
    }  
    
    //renvoie une requête préparée
    public PreparedStatement prepare(String sql) throws SQLException{
        Logger.getLogger(SQLite.class.getName()).log(Level.INFO, sql);
        PreparedStatement prepared=connexion.prepareStatement(sql);
        return prepared;      
    }
}
