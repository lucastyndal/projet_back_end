/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Entity;

import DAO.AcademieDAO;
import DAO.AdresseDAO;
import DAO.CaracteristiqueDAO;
import DAO.CommuneDAO;
import DAO.DepartementDAO;
import DAO.EtablissementDAO;
import DAO.FormationDAO;
import DAO.RegionDAO;
import DAO.SectionDAO;
import jakarta.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author TYNDAL Lucas
 */
@XmlRootElement(name = "DataEtablissement")
public class DataEtablissement {
    Academie academie;
    Adresse adresse;
    Caracteristiques caracteristique;
    Commune commune;
    Departement departement;
    Etablissement etablissement;
    Formations formation;
    Region region;
    Sections section;
    
    public DataEtablissement (
        Academie academie,
        Adresse adresse,
        Caracteristiques caracteristique,
        Commune commune,
        Departement departement,
        Etablissement etablissement,
        Formations formation,
        Region region,
        Sections section){
        
        this.academie = academie;
        this.adresse = adresse;
        this.caracteristique = caracteristique;
        this.commune = commune;
        this.departement  = departement;
        this.etablissement = etablissement;
        this.formation = formation;
        this.region = region;
        this.section = section;
    }
    
    public void ajoutBDD(){
        AcademieDAO.creer_Academie(academie);
        AdresseDAO.creer_Adresse(adresse);
        CaracteristiqueDAO.creer_Caracteristiques(caracteristique);
        CommuneDAO.creer_Commune(commune);
        DepartementDAO.creer_d(departement);
        EtablissementDAO.creer_Etablissement(etablissement);
        FormationDAO.creer_Formations(formation);
        RegionDAO.creer_r(region);
        SectionDAO.creer_Sections(section);
    }
    
}
