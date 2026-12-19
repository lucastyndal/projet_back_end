/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.creationbdd;

import CSVlecture.Lecteur;
import Entity.DataEtablissement;
import HTTP.DataEtablissementClient;
import Logic.CreationBDD;
import Logic.ObtenirInformation;
import java.io.File;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author TYNDAL Lucas
 */
public class Application {

    public static void main(String[] args) throws IOException {
        
        CreationBDD.creation();
        ObtenirInformation.information();
        return;
    }
}
