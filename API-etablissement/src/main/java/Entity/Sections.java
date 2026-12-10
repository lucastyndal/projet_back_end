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
@XmlRootElement(name = "Sections")
public class Sections {

    private String uai = "undefine";

    private String section_arts = "undefine";
    private String section_cinema = "undefine";
    private String section_sport = "undefine";
    private String section_theatre = "undefine";
    private String section_europeenne = "undefine";
    private String section_internationale = "undefine";

    public Sections(){}
    
    public Sections(String uai,
            String section_arts,
            String section_cinema,
            String section_sport,
            String section_theatre,
            String section_europeenne,
            String section_internationale) {

        this.uai = uai;
        this.section_arts = section_arts;
        this.section_cinema = section_cinema;
        this.section_sport = section_sport;
        this.section_theatre = section_theatre;
        this.section_europeenne = section_europeenne;
        this.section_internationale = section_internationale;
    }

    @XmlElement(name = "uai", required = true, nillable = true)
    public String getuai() {
        return this.uai;
    }

    @XmlElement(name = "section_arts", required = true, nillable = true)
    public String getsection_arts() {
        return this.section_arts;
    }

    @XmlElement(name = "section_cinema", required = true, nillable = true)
    public String getsection_cinema() {
        return this.section_cinema;
    }

    @XmlElement(name = "section_sport", required = true, nillable = true)
    public String getsection_sport() {
        return this.section_sport;
    }

    @XmlElement(name = "section_theatre", required = true, nillable = true)
    public String getsection_theatre() {
        return this.section_theatre;
    }

    @XmlElement(name = "section_europeenne", required = true, nillable = true)
    public String getsection_europeenne() {
        return this.section_europeenne;
    }

    @XmlElement(name = "section_internationale", required = true, nillable = true)
    public String getsection_internationale() {
        return this.section_internationale;
    }

    public void setuai(String uai) {
        this.uai = uai;
    }

    public void setsection_arts(String section_arts) {
        this.section_arts = section_arts;
    }

    public void setsection_cinema(String section_cinema) {
        this.section_cinema = section_cinema;
    }

    public void setsection_sport(String section_sport) {
        this.section_sport = section_sport;
    }

    public void setsection_theatre(String section_theatre) {
        this.section_theatre = section_theatre;
    }

    public void setsection_europeenne(String section_europeenne) {
        this.section_europeenne = section_europeenne;
    }

    public void setsection_internationale(String section_internationale) {
        this.section_internationale = section_internationale;
    }
}