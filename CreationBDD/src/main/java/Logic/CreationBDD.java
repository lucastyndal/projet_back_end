/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Logic;

import CSVlecture.Lecteur;
import Entity.DataEtablissement;
import HTTP.DataEtablissementClient;
import com.mycompany.creationbdd.Application;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author TYNDAL Lucas
 */
public class CreationBDD {
    private static final int nbEnvoie = 200;
    private static final int nbPacket = 1;
    public static void creation() throws IOException{
        Lecteur csv = new Lecteur ("src\\main\\java\\Resources\\jeu_de_donne.csv");
        csv.lecture();
        DataEtablissement[] datas = new DataEtablissement[nbEnvoie];
        
        DataEtablissementClient client= new DataEtablissementClient();
        try {
            client.getKey();
        } catch (InterruptedException ex) {
            Logger.getLogger(Application.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        DataEtablissement data = csv.lectureLigne();
        final int nbMaxEtablissement = nbEnvoie*nbPacket;
        int compteur =0;
        while(data != null && nbMaxEtablissement> compteur){
           for(int i = 0; i<nbEnvoie; i++){
               datas[i] = data;
               data = csv.lectureLigne();
               compteur++;
           }
           System.out.println("envoie demande attendte de réponse...");
           if(!client.creer(datas)){
               System.out.println("erreur");
               break;
            }
           else{
               System.out.println("envoie fait");
           }
        } 
        return;
    }
}
