/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DTO;

import jakarta.xml.bind.annotation.XmlElement;

/**
 *
 * @author TYNDAL Lucas
 */
public class EtablissementStat {
    private String uai;
    private int nombre_eleves;
    private String date_maj_ligne;
    private String telephone;
    private String fax;
    private String mail;
    private String web;
    
    public EtablissementStat(){
        
    }
    
    @XmlElement(name = "nombre_eleves", required = true, nillable = true)
    public int getnombre_eleves() {
        return this.nombre_eleves;
    }
    
    @XmlElement(name = "uai", required = true, nillable = true)
    public String getuai() {
        return this.uai;
    }
    @XmlElement(name = "telephone", required = true, nillable = true)
    public String gettelephone() {
        return this.telephone;
    }

    @XmlElement(name = "fax", required = true, nillable = true)
    public String getfax() {
        return this.fax;
    }

    @XmlElement(name = "mail", required = true, nillable = true)
    public String getmail() {
        return this.mail;
    }

    @XmlElement(name = "web", required = true, nillable = true)
    public String getweb() {
        return this.web;
    }
    
    @XmlElement(name = "date_maj_ligne", required = true, nillable = true)
    public String getdate_maj_ligne() {
        return this.date_maj_ligne;
    }
    
    public void setuai(String uai) {
        this.uai = uai;
    }
    
    public void setfax(String fax) {
        this.fax = fax;
    }

    public void setmail(String mail) {
        this.mail = mail;
    }

    public void setweb(String web) {
        this.web = web;
    }
    
    public void setnombre_eleves(int nombre_eleves) {
        this.nombre_eleves = nombre_eleves;
    }
    
    public void setdate_maj_ligne(String date_maj_ligne) {
        this.date_maj_ligne = date_maj_ligne;
    }

}
