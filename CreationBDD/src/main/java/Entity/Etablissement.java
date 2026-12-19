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
@XmlRootElement(name = "Etablissement")
public class Etablissement {
    private String uai = "undefine";

    private String nom_etablissement = "undefine";
    private String type_etablissement = "undefine";
    private String statut_public_prive = "undefine";

    private String telephone = "undefine";
    private String fax = "undefine";
    private String mail = "undefine";
    private String web = "undefine";

    private String siren_siret = "undefine";
    private String ministre_tutelle = "undefine";

    private int nombre_eleves;

    private String date_ouverture = "undefine";
    private String date_maj_ligne = "undefine";

    private int code_nature;
    private String libelle_nature = "undefine";

    private int id_adresse;
    private String code_commune = "undefine";
    private String code_academie = "undefine";
    
    public Etablissement(){}

    public Etablissement(String uai, String nom_etablissement,
            String type_etablissement, String statut_public_prive,
            String telephone, String fax, String mail, String web,
            String siren_siret, String ministre_tutelle,
            int nombre_eleves, String date_ouverture,
            String date_maj_ligne, int code_nature,
            String libelle_nature, int id_adresse,
            String code_commune, String code_academie) {

        this.uai = uai;
        this.nom_etablissement = nom_etablissement;
        this.type_etablissement = type_etablissement;
        this.statut_public_prive = statut_public_prive;
        this.telephone = telephone;
        this.fax = fax;
        this.mail = mail;
        this.web = web;
        this.siren_siret = siren_siret;
        this.ministre_tutelle = ministre_tutelle;
        this.nombre_eleves = nombre_eleves;
        this.date_ouverture = date_ouverture;
        this.date_maj_ligne = date_maj_ligne;
        this.code_nature = code_nature;
        this.libelle_nature = libelle_nature;
        this.id_adresse = id_adresse;
        this.code_commune = code_commune;
        this.code_academie = code_academie;
    }

    @XmlElement(name = "uai", required = true, nillable = true)
    public String getuai() {
        return this.uai;
    }

    @XmlElement(name = "nom_etablissement", required = true, nillable = true)
    public String getnom_etablissement() {
        return this.nom_etablissement;
    }

    @XmlElement(name = "type_etablissement", required = true, nillable = true)
    public String gettype_etablissement() {
        return this.type_etablissement;
    }

    @XmlElement(name = "statut_public_prive", required = true, nillable = true)
    public String getstatut_public_prive() {
        return this.statut_public_prive;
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

    @XmlElement(name = "siren_siret", required = true, nillable = true)
    public String getsiren_siret() {
        return this.siren_siret;
    }

    @XmlElement(name = "ministre_tutelle", required = true, nillable = true)
    public String getministre_tutelle() {
        return this.ministre_tutelle;
    }

    @XmlElement(name = "nombre_eleves", required = true, nillable = true)
    public int getnombre_eleves() {
        return this.nombre_eleves;
    }

    @XmlElement(name = "date_ouverture", required = true, nillable = true)
    public String getdate_ouverture() {
        return this.date_ouverture;
    }

    @XmlElement(name = "date_maj_ligne", required = true, nillable = true)
    public String getdate_maj_ligne() {
        return this.date_maj_ligne;
    }

    @XmlElement(name = "code_nature", required = true, nillable = true)
    public int getcode_nature() {
        return this.code_nature;
    }

    @XmlElement(name = "libelle_nature", required = true, nillable = true)
    public String getlibelle_nature() {
        return this.libelle_nature;
    }

    @XmlElement(name = "id_adresse", required = true, nillable = true)
    public int getid_adresse() {
        return this.id_adresse;
    }

    @XmlElement(name = "code_commune", required = true, nillable = true)
    public String getcode_commune() {
        return this.code_commune;
    }

    @XmlElement(name = "code_academie", required = true, nillable = true)
    public String getcode_academie() {
        return this.code_academie;
    }

    public void setuai(String uai) {
        this.uai = uai;
    }

    public void setnom_etablissement(String nom_etablissement) {
        this.nom_etablissement = nom_etablissement;
    }

    public void settype_etablissement(String type_etablissement) {
        this.type_etablissement = type_etablissement;
    }

    public void setstatut_public_prive(String statut_public_prive) {
        this.statut_public_prive = statut_public_prive;
    }

    public void settelephone(String telephone) {
        this.telephone = telephone;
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

    public void setsiren_siret(String siren_siret) {
        this.siren_siret = siren_siret;
    }

    public void setministre_tutelle(String ministre_tutelle) {
        this.ministre_tutelle = ministre_tutelle;
    }

    public void setnombre_eleves(int nombre_eleves) {
        this.nombre_eleves = nombre_eleves;
    }

    public void setdate_ouverture(String date_ouverture) {
        this.date_ouverture = date_ouverture;
    }

    public void setdate_maj_ligne(String date_maj_ligne) {
        this.date_maj_ligne = date_maj_ligne;
    }

    public void setcode_nature(int code_nature) {
        this.code_nature = code_nature;
    }

    public void setlibelle_nature(String libelle_nature) {
        this.libelle_nature = libelle_nature;
    }

    public void setid_adresse(int id_adresse) {
        this.id_adresse = id_adresse;
    }

    public void setcode_commune(String code_commune) {
        this.code_commune = code_commune;
    }

    public void setcode_academie(String code_academie) {
        this.code_academie = code_academie;
    }
    
    @Override
    public String toString() {
        return "Etablissemnt{uai=" + uai + ", nom='" + nom_etablissement + "'}";
    }
}
