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
@XmlRootElement(name = "Region")
public class Region {
    private String code_region="undefine";
    private String libelle_region="undefine";
    
    //constructeurs publics
    public Region(){}
    
    public Region (String code_region, String libelle_region){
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

    public void setcode_region(String code_region) {
        this.code_region = code_region;
    }

    public void setlibelle_region(String libelle_region) {
        this.libelle_region = libelle_region;
    }
    
    @Override
    public String toString() {
        return "Region{id=" + code_region + ", nom='" + libelle_region + "'}";
    }
}
