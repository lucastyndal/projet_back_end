/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DTO;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;

/**
 *
 * @author TYNDAL Lucas
 */
@XmlRootElement(name = "RegionStat")
public class RegionStat {
    private String code_region="undefine";
    private String libelle_region="undefine";
    private int nbEleve = 0;
    private int nbEtablissement = 0;
    
    public RegionStat(){}
    
    public RegionStat (String code_region, String libelle_region){
        this.libelle_region = libelle_region;
        this.code_region = code_region;
    }
    
     //getters et setters 
    //avec anotations    
    @XmlElement(name="code_region",required = true, nillable = true)
    public String getcode_region(){
        return this.code_region; 
    }
    
    @XmlElement(name="libelle_region",required = true, nillable = true)
    public String getlibelle_region() {
        return libelle_region; 
    }
    
    @XmlElement(name="nbElever",required = true)
    public int getnbEleve(){
        return this.nbEleve;
    }
    
    @XmlElement(name="nbEtablissement",required = true)
    public int getnbEtablissement(){
        return this.nbEtablissement;
    }

    public void setTitre(String code_region) {
        this.code_region = code_region;
    }

    public void setlibelle_region(String libelle_region) {
        this.libelle_region = libelle_region;
    }
    
    public void setnbEleve(int nbEleve){
        this.nbEleve = nbEleve;
    }
    
    public void setnbEtablissement(int nbEtablissement){
        this.nbEtablissement = nbEtablissement;
    }
}
