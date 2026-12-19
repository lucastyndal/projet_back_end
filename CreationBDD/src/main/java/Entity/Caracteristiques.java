/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Entity;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;

/**
 *
 * @author TYNDAL Lucas
 */
@XmlRootElement(name = "Caracteristiques")
public class Caracteristiques {
    private String uai = "undefine";

    private boolean restauration;
    private boolean hebergement;

    private boolean ecole_maternelle;
    private boolean ecole_elementaire;

    private boolean lycee_agricole;
    private boolean lycee_militaire;
    private boolean lycee_des_metiers;

    private boolean multi_uai;

    private boolean rpi_concentre;

    public Caracteristiques(){}
    
    public Caracteristiques(String uai,
            boolean restauration,
            boolean hebergement,
            boolean ecole_maternelle,
            boolean ecole_elementaire,
            boolean lycee_agricole,
            boolean lycee_militaire,
            boolean lycee_des_metiers,
            boolean multi_uai,
            boolean rpi_concentre) {

        this.uai = uai;
        this.restauration = restauration;
        this.hebergement = hebergement;
        this.ecole_maternelle = ecole_maternelle;
        this.ecole_elementaire = ecole_elementaire;
        this.lycee_agricole = lycee_agricole;
        this.lycee_militaire = lycee_militaire;
        this.lycee_des_metiers = lycee_des_metiers;
        this.multi_uai = multi_uai;
        this.rpi_concentre = rpi_concentre;
    }

    @XmlElement(name = "uai", required = true, nillable = true)
    public String getuai() {
        return this.uai;
    }

    @XmlElement(name = "restauration", required = true, nillable = true)
    public boolean getrestauration() {
        return this.restauration;
    }

    @XmlElement(name = "hebergement", required = true, nillable = true)
    public boolean gethebergement() {
        return this.hebergement;
    }

    @XmlElement(name = "ecole_maternelle", required = true, nillable = true)
    public boolean getecole_maternelle() {
        return this.ecole_maternelle;
    }

    @XmlElement(name = "ecole_elementaire", required = true, nillable = true)
    public boolean getecole_elementaire() {
        return this.ecole_elementaire;
    }

    @XmlElement(name = "lycee_agricole", required = true, nillable = true)
    public boolean getlycee_agricole() {
        return this.lycee_agricole;
    }

    @XmlElement(name = "lycee_militaire", required = true, nillable = true)
    public boolean getlycee_militaire() {
        return this.lycee_militaire;
    }

    @XmlElement(name = "lycee_des_metiers", required = true, nillable = true)
    public boolean getlycee_des_metiers() {
        return this.lycee_des_metiers;
    }

    @XmlElement(name = "multi_uai", required = true, nillable = true)
    public boolean getmulti_uai() {
        return this.multi_uai;
    }

    @XmlElement(name = "rpi_concentre", required = true, nillable = true)
    public boolean getrpi_concentre() {
        return this.rpi_concentre;
    }

    public void setuai(String uai) {
        this.uai = uai;
    }

    public void setrestauration(boolean restauration) {
        this.restauration = restauration;
    }

    public void sethebergement(boolean hebergement) {
        this.hebergement = hebergement;
    }

    public void setecole_maternelle(boolean ecole_maternelle) {
        this.ecole_maternelle = ecole_maternelle;
    }

    public void setecole_elementaire(boolean ecole_elementaire) {
        this.ecole_elementaire = ecole_elementaire;
    }

    public void setlycee_agricole(boolean lycee_agricole) {
        this.lycee_agricole = lycee_agricole;
    }

    public void setlycee_militaire(boolean lycee_militaire) {
        this.lycee_militaire = lycee_militaire;
    }

    public void setlycee_des_metiers(boolean lycee_des_metiers) {
        this.lycee_des_metiers = lycee_des_metiers;
    }

    public void setmulti_uai(boolean multi_uai) {
        this.multi_uai = multi_uai;
    }

    public void setrpi_concentre(boolean rpi_concentre) {
        this.rpi_concentre = rpi_concentre;
    }
    
}
