/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Entity;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlRootElement(name = "Formations")
public class Formations {

    private String uai = "undefine";

    private String apprentissage = "undefine";
    private String voie_generale = "undefine";
    private String voie_technologique = "undefine";
    private String voie_professionnelle = "undefine";

    private String post_bac = "undefine";
    private String segpa = "undefine";
    private String greta = "undefine";

    public Formations(){}
    
    public Formations(String uai,
            String apprentissage,
            String voie_generale,
            String voie_technologique,
            String voie_professionnelle,
            String post_bac,
            String segpa,
            String greta) {

        this.uai = uai;
        this.apprentissage = apprentissage;
        this.voie_generale = voie_generale;
        this.voie_technologique = voie_technologique;
        this.voie_professionnelle = voie_professionnelle;
        this.post_bac = post_bac;
        this.segpa = segpa;
        this.greta = greta;
    }

    @XmlElement(name = "uai", required = true, nillable = true)
    public String getuai() {
        return this.uai;
    }

    @XmlElement(name = "apprentissage", required = true, nillable = true)
    public String getapprentissage() {
        return this.apprentissage;
    }

    @XmlElement(name = "voie_generale", required = true, nillable = true)
    public String getvoie_generale() {
        return this.voie_generale;
    }

    @XmlElement(name = "voie_technologique", required = true, nillable = true)
    public String getvoie_technologique() {
        return this.voie_technologique;
    }

    @XmlElement(name = "voie_professionnelle", required = true, nillable = true)
    public String getvoie_professionnelle() {
        return this.voie_professionnelle;
    }

    @XmlElement(name = "post_bac", required = true, nillable = true)
    public String getpost_bac() {
        return this.post_bac;
    }

    @XmlElement(name = "segpa", required = true, nillable = true)
    public String getsegpa() {
        return this.segpa;
    }

    @XmlElement(name = "greta", required = true, nillable = true)
    public String getgreta() {
        return this.greta;
    }

    public void setuai(String uai) {
        this.uai = uai;
    }

    public void setapprentissage(String apprentissage) {
        this.apprentissage = apprentissage;
    }

    public void setvoie_generale(String voie_generale) {
        this.voie_generale = voie_generale;
    }

    public void setvoie_technologique(String voie_technologique) {
        this.voie_technologique = voie_technologique;
    }

    public void setvoie_professionnelle(String voie_professionnelle) {
        this.voie_professionnelle = voie_professionnelle;
    }

    public void setpost_bac(String post_bac) {
        this.post_bac = post_bac;
    }

    public void setsegpa(String segpa) {
        this.segpa = segpa;
    }

    public void setgreta(String greta) {
        this.greta = greta;
    }
}