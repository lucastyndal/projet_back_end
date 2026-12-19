/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Entity;

/**
 *
 * @author TYNDAL Lucas
 */
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;
/**
 *
 * @author TYNDAL Lucas
 */
@XmlRootElement(name = "Adresse")
public class Adresse {
    private int id_adresse;
    private String adresse_1 = "undefine";
    private String adresse_2 = "undefine";
    private String adresse_3 = "undefine";
    private double latitude;
    private double longitude;
    private String position = "undefine";
    private String precision_localisation = "undefine";
    
    public Adresse(){}

    public Adresse(int id_adresse, String adresse_1, String adresse_2,
                   String adresse_3, double latitude, double longitude,
                   String position, String precision_localisation) {

        this.id_adresse = id_adresse;
        this.adresse_1 = adresse_1;
        this.adresse_2 = adresse_2;
        this.adresse_3 = adresse_3;
        this.latitude = latitude;
        this.longitude = longitude;
        this.position = position;
        this.precision_localisation = precision_localisation;
    }

    // getters et setters
    // avec annotations

    @XmlElement(name = "id_adresse", required = true, nillable = true)
    public int getid_adresse() {
        return this.id_adresse;
    }

    @XmlElement(name = "adresse_1", required = true, nillable = true)
    public String getadresse_1() {
        return this.adresse_1;
    }

    @XmlElement(name = "adresse_2", required = true, nillable = true)
    public String getadresse_2() {
        return this.adresse_2;
    }

    @XmlElement(name = "adresse_3", required = true, nillable = true)
    public String getadresse_3() {
        return this.adresse_3;
    }

    @XmlElement(name = "latitude", required = true, nillable = true)
    public double getlatitude() {
        return this.latitude;
    }

    @XmlElement(name = "longitude", required = true, nillable = true)
    public double getlongitude() {
        return this.longitude;
    }

    @XmlElement(name = "position", required = true, nillable = true)
    public String getposition() {
        return this.position;
    }

    @XmlElement(name = "precision_localisation", required = true, nillable = true)
    public String getprecision_localisation() {
        return this.precision_localisation;
    }

    public void setid_adresse(int id_adresse) {
        this.id_adresse = id_adresse;
    }

    public void setadresse_1(String adresse_1) {
        this.adresse_1 = adresse_1;
    }

    public void setadresse_2(String adresse_2) {
        this.adresse_2 = adresse_2;
    }

    public void setadresse_3(String adresse_3) {
        this.adresse_3 = adresse_3;
    }

    public void setlatitude(double latitude) {
        this.latitude = latitude;
    }

    public void setlongitude(double longitude) {
        this.longitude = longitude;
    }

    public void setposition(String position) {
        this.position = position;
    }

    public void setprecision_localisation(String precision_localisation) {
        this.precision_localisation = precision_localisation;
    }
}
