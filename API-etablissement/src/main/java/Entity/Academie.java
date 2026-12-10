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
@XmlRootElement(name = "Academie")
public class Academie {
    private String code_academie = "undefine";
    private String libelle_academie = "undefine";
    
    public Academie() {
}

    public Academie(String code_academie, String libelle_academie) {
        this.code_academie = code_academie;
        this.libelle_academie = libelle_academie;
    }

    // getters et setters
    // avec annotations

    @XmlElement(name = "code_academie", required = true, nillable = true)
    public String getcode_academie() {
        return this.code_academie;
    }

    @XmlElement(name = "libelle_academie", required = true, nillable = true)
    public String getlibelle_academie() {
        return this.libelle_academie;
    }

    public void setcode_academie(String code_academie) {
        this.code_academie = code_academie;
    }

    public void setlibelle_academie(String libelle_academie) {
        this.libelle_academie = libelle_academie;
    }
}