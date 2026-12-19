/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Logic;

import DTO.EtablissementStat;
import DTO.RegionStat;
import Entity.Etablissement;
import Entity.Region;
import HTTP.DataEtablissementClient;
import HTTP.DataGetRessource;
import java.io.IOException;
import java.util.Arrays;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author TYNDAL Lucas
 */
public class ObtenirInformation {
    public static void information(){
        DataEtablissementClient dataMJ = new DataEtablissementClient();
        RegionStat nbEleve = null;
        Etablissement etablissement;
        DataGetRessource data = new DataGetRessource();
        int nb_ressource = data.getnbRessource();
        System.out.println("On a "+ nb_ressource+" élément dans la BDD");
        Region [] regions = data.getRegion();
        
        System.out.println("liste des regions dans la BDD");
        for (Region region : regions) {
            System.out.println(region);
            
        }
        Etablissement[] etablissements = null;
        if(regions.length>0){
            etablissements = data.getEtablissement(regions[0].getcode_region());
            nbEleve = data.getEtudiantbyregion(regions[0].getcode_region());
            
        }
        if(etablissements != null) {
            for (Etablissement e : etablissements){
                System.out.println(e);
            }
            System.out.println("pour "+nbEleve.getnbEleve()+" d'élève");
            if(etablissements.length>0){
                etablissement = etablissements[0];
                try {
                    
                    dataMJ.getKey();
                    
                    EtablissementStat es = new EtablissementStat();
                    es.setuai(etablissement.getuai());
                    es.setdate_maj_ligne("20/10/26");
                    es.setfax("je_sais_pas_c_quoi_un_fax");
                    es.setmail(etablissement.getmail());
                    es.setnombre_eleves(10);
                    es.setweb("salut");
                    
                    if (dataMJ.update(es)){
                        System.out.println("changement d'etablissement");
                        
                        etablissement = data.getEtablissementByUIA(etablissement.getuai());
                        System.out.println("Nouveau fax est " + etablissement.getfax());
                        System.out.println("essayer suprimer etablissement");
                        dataMJ.delete(etablissement.getuai());
                        if(data.getEtablissementByUIA(etablissement.getuai())== null){
                            System.out.println("etablissement a bien été supprimé");
                        }
                    }
                } catch (IOException ex) {
                    Logger.getLogger(ObtenirInformation.class.getName()).log(Level.SEVERE, null, ex);
                } catch (InterruptedException ex) {
                    Logger.getLogger(ObtenirInformation.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
            
        
        }
        
        
        
        
        
        
    }
    
}
