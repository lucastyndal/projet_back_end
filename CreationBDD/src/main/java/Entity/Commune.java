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
@XmlRootElement(name = "Commune")
public class Commune {
    private String code_commune = "undefine";
    private String nom_commune = "undefine";
    private String code_postal = "undefine";
    private String code_departement = "undefine";
    
    public Commune(){}

    public Commune(String code_commune, String nom_commune,
                   String code_postal, String code_departement) {
        this.code_commune = code_commune;
        this.nom_commune = nom_commune;
        this.code_postal = code_postal;
        this.code_departement = code_departement;
    }

    // getters et setters
    // avec annotations

    @XmlElement(name = "code_commune", required = true, nillable = true)
    public String getcode_commune() {
        return this.code_commune;
    }

    @XmlElement(name = "nom_commune", required = true, nillable = true)
    public String getnom_commune() {
        return this.nom_commune;
    }

    @XmlElement(name = "code_postal", required = true, nillable = true)
    public String getcode_postal() {
        return this.code_postal;
    }

    @XmlElement(name = "code_departement", required = true, nillable = true)
    public String getcode_departement() {
        return this.code_departement;
    }

    public void setcode_commune(String code_commune) {
        this.code_commune = code_commune;
    }

    public void setnom_commune(String nom_commune) {
        this.nom_commune = nom_commune;
    }

    public void setcode_postal(String code_postal) {
        this.code_postal = code_postal;
    }

    public void setcode_departement(String code_departement) {
        this.code_departement = code_departement;
    }
}
