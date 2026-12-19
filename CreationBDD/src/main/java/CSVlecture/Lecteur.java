/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CSVlecture;

import Entity.Academie;
import Entity.Adresse;
import Entity.Caracteristiques;
import Entity.Commune;
import Entity.DataEtablissement;
import Entity.Departement;
import Entity.Etablissement;
import Entity.Formations;
import Entity.Region;
import Entity.Sections;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author TYNDAL Lucas
 */
public class Lecteur {
    private String fichier;
    private BufferedReader br;
    
    public Lecteur (String fichier) {
        this.fichier = fichier;
        try {
            br = new BufferedReader(new FileReader(fichier));
        } catch (FileNotFoundException ex) {
            System.out.println(System.getProperty("user.dir"));
            System.out.println("Fichier non trouvé : " + fichier);
        }
    }
    private Region completeRegion(String[] c){
        Region region = new Region();

        region.setcode_region(c[15]);
        region.setlibelle_region(c[16]);
        
        return region;  
    }
    
    private Departement completeDepartement(String[] c){
        Departement departement = new Departement();

        departement.setcode_departement(c[11]);
        departement.setlibelle_departement(c[12]);
        departement.setcode_region(c[15]);
        
        return departement;
    }
    
    private Academie completeAcademie(String[] c){
        Academie academie = new Academie();

        academie.setcode_academie(c[13]);
        academie.setlibelle_academie(c[14]);
        return academie;
    }
    
    private Commune completeCommune(String[] c){
        Commune commune = new Commune();
        commune.setcode_commune(c[9]);
        commune.setnom_commune(c[10]);  
        commune.setcode_postal(c[8]);
        commune.setcode_departement(c[11]);

        return commune;
    }
    
    public static Double parseDoubleSafe(String valeur) {

        if (valeur == null || valeur.isBlank()) {
            return 0.;
        }

        return Double.parseDouble(valeur);
    }
    
    private Adresse completeAdresse(String[] c){
        Adresse adresse = new Adresse();

        adresse.setadresse_1(c[5]);
        adresse.setadresse_2(c[6]);
        adresse.setadresse_3(c[7]);
        adresse.setlatitude(parseDoubleSafe(c[50]));
        adresse.setlongitude(parseDoubleSafe(c[51]));
        adresse.setposition(c[52]);
        adresse.setprecision_localisation(c[53]);

        return adresse;
    }
    
    private Etablissement completeEtablissement(String[] c){
        Etablissement e = new Etablissement();

        e.setuai(c[0]);
        e.settype_etablissement(c[1]);
        e.setstatut_public_prive(c[2]);

        e.setnom_etablissement(c[4]);

        e.settelephone(c[22]);
        e.setfax(c[23]);
        e.setweb(c[24]);
        e.setmail(c[25]);

        e.setsiren_siret(c[43]);

        e.setnombre_eleves(
            c[41].isEmpty() ? 0 : Integer.parseInt(c[41]));

        e.setdate_ouverture(c[54]);

        e.setdate_maj_ligne(c[55]);

        e.setcode_nature(
            c[61].isEmpty() ? 0 : Integer.parseInt(c[61]));

        e.setlibelle_nature(c[62]);
        
        e.setcode_academie(c[13]);
        e.setcode_commune(c[9]);
        e.setid_adresse(-1);

        return e;
    }
    
    private Caracteristiques completeCaracteristiques (String[] c) {
        Caracteristiques car = new Caracteristiques();
        
        car.setuai(c[0]);

        car.setrestauration("1".equals(c[26]));
        car.sethebergement("1".equals(c[27]));

        car.setecole_maternelle("1".equals(c[17]));
        car.setecole_elementaire("1".equals(c[18]));

        car.setlycee_agricole("1".equals(c[39]));
        car.setlycee_militaire("1".equals(c[40]));

        car.setlycee_des_metiers("1".equals(c[29]));

        car.setmulti_uai("1".equals(c[58]));

        car.setrpi_concentre("1".equals(c[59]));
        return car;
    }
    
    private Formations completeFormations (String[] c){
        Formations f = new Formations();
        
        f.setuai(c[0]);

        f.setapprentissage(c[30]);

        f.setvoie_generale(c[19]);
        f.setvoie_technologique(c[20]);
        f.setvoie_professionnelle(c[21]);

        f.setpost_bac(c[32]);
        f.setsegpa(c[31]);
        f.setgreta(c[42]);
        return f;
    }
    
    private Sections completeSections (String[] c){
        Sections section = new Sections();
        
        section.setuai(c[0]);

        section.setsection_arts(c[33]);
        section.setsection_cinema(c[34]);
        section.setsection_theatre(c[35]);
        section.setsection_sport(c[36]);

        section.setsection_internationale(c[37]);
        section.setsection_europeenne(c[38]);

        return section;
    }
    
    
    public DataEtablissement lectureLigne(){
        String ligne;
        try {
            ligne = br.readLine();
        } catch (IOException ex) {
            return null;
        }
        if(ligne != null){
            String[] colonnes = ligne.split(";");
            DataEtablissement data = new DataEtablissement();
            
            data.setAcademie(this.completeAcademie(colonnes));
            data.setAdresse(this.completeAdresse(colonnes));
            data.setCaracteristique(this.completeCaracteristiques(colonnes));
            data.setCommune(this.completeCommune(colonnes));
            data.setEtablissement(this.completeEtablissement(colonnes));
            data.setFormation(this.completeFormations(colonnes));
            data.setSection(this.completeSections(colonnes));
            data.setRegion(this.completeRegion(colonnes));
            data.setDepartement(this.completeDepartement(colonnes));
            
            return data;
        }
        
        return null;
        
    }
    
    public void lecture() throws IOException{
        System.out.println(br.readLine());
    }
    
}
