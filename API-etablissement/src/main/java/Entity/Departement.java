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
@XmlRootElement(name = "Departement")
public class Departement {
    private String code_region="undefine";
    private String libelle_departement="undefine";
    private String code_departement="undefine";
    
    public Departement(){}
    
    public Departement(String code_region, String libelle_departement, String code_departement){
        this.code_departement = code_departement;
        this.code_region = code_region;
        this.libelle_departement = libelle_departement;
    }
    
    //getters et setters 
    //avec anotations    
    @XmlElement(name="code_region",required = true, nillable = true)
    public String getcode_region(){
        return this.code_region; 
    }
    
    @XmlElement(name="libelle_departement",required = true, nillable = true)
    public String getlibelle_departement() {
        return libelle_departement; 
    }
    
    @XmlElement(name="code_departement",required = true, nillable = true)
    public String getcode_departement() {
        return this.code_departement;
    }

    public void setcode_region(String code_region) {
        this.code_region = code_region;
    }

    public void setlibelle_departement(String libelle_departement) {
        this.libelle_departement = libelle_departement;
    }
    
    public void setcode_departement(String code_departement){
        this.code_departement = code_departement;
    }
}
