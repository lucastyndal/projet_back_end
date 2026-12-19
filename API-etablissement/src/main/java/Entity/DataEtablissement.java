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
import jakarta.xml.bind.annotation.XmlElement;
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
    
    public DataEtablissement(){};
    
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
        int id_adress = AdresseDAO.creer_Adresse(adresse);
        CaracteristiqueDAO.creer_Caracteristiques(caracteristique);
        CommuneDAO.creer_Commune(commune);
        DepartementDAO.creer_d(departement);
        FormationDAO.creer_Formations(formation);
        RegionDAO.creer_r(region);
        SectionDAO.creer_Sections(section);
        EtablissementDAO.creer_Etablissement(etablissement,id_adress);
    }
    
    @XmlElement(name = "academie", required = true, nillable = true)
    public Academie getAcademie() {
        return academie;
    }

    @XmlElement(name = "adresse", required = true, nillable = true)
    public Adresse getAdresse() {
        return adresse;
    }

    @XmlElement(name = "caracteristique", required = true, nillable = true)
    public Caracteristiques getCaracteristique() {
        return caracteristique;
    }

    @XmlElement(name = "commune", required = true, nillable = true)
    public Commune getCommune() {
        return commune;
    }

    @XmlElement(name = "departement", required = true, nillable = true)
    public Departement getDepartement() {
        return departement;
    }

    @XmlElement(name = "etablissement", required = true, nillable = true)
    public Etablissement getEtablissement() {
        return etablissement;
    }

    @XmlElement(name = "formation", required = true, nillable = true)
    public Formations getFormation() {
        return formation;
    }

    @XmlElement(name = "region", required = true, nillable = true)
    public Region getRegion() {
        return region;
    }

    @XmlElement(name = "section", required = true, nillable = true)
    public Sections getSection() {
        return section;
    }

    public void setAcademie(Academie academie) {
        this.academie = academie;
    }

    public void setAdresse(Adresse adresse) {
        this.adresse = adresse;
    }

    public void setCaracteristique(Caracteristiques caracteristique) {
        this.caracteristique = caracteristique;
    }

    public void setCommune(Commune commune) {
        this.commune = commune;
    }

    public void setDepartement(Departement departement) {
        this.departement = departement;
    }

    public void setEtablissement(Etablissement etablissement) {
        this.etablissement = etablissement;
    }

    public void setFormation(Formations formation) {
        this.formation = formation;
    }

    public void setRegion(Region region) {
        this.region = region;
    }

    public void setSection(Sections section) {
        this.section = section;
    }
    
}
