/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package HTTP;

import DTO.RegionStat;
import Entity.Etablissement;
import Entity.Region;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author TYNDAL Lucas
 */
public class DataGetRessource {
    private static final String BASE_URL = "http://localhost:8080/API-etablissement/resources/etablissement";
    private final HttpClient client = HttpClient.newHttpClient();
    private final ObjectMapper mapper = new ObjectMapper();
    
    public Region[] getRegion(){
        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(BASE_URL+"/region"))
                    .header("Content-Type", "application/json")
                    .GET()
                    .build();
            HttpResponse<String> response = client.send(
                    request,
                    HttpResponse.BodyHandlers.ofString());
            
            System.out.println(response);
            
            return mapper.readValue(response.body(), Region[].class);
            
        } catch (IOException ex) {
            Logger.getLogger(DataGetRessource.class.getName()).log(Level.SEVERE, null, ex);
        } catch (InterruptedException ex) {
            Logger.getLogger(DataGetRessource.class.getName()).log(Level.SEVERE, null, ex);
        }
        return null;
    }
    
    public Etablissement[] getEtablissement(String idRegion){
        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(BASE_URL+"/parregion/"+idRegion))
                    .header("Content-Type", "application/json")
                    .GET()
                    .build();
            HttpResponse<String> response = client.send(
                    request,
                    HttpResponse.BodyHandlers.ofString());
            
            return mapper.readValue(response.body(), Etablissement[].class);
            
        } catch (IOException ex) {
            Logger.getLogger(DataGetRessource.class.getName()).log(Level.SEVERE, null, ex);
        } catch (InterruptedException ex) {
            Logger.getLogger(DataGetRessource.class.getName()).log(Level.SEVERE, null, ex);
        }
        return null;
    }
    
    public int getnbRessource(){
        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(BASE_URL+"/nbRessource"))
                    .header("Content-Type", "application/json")
                    .GET()
                    .build();
            HttpResponse<String> response = client.send(
                    request,
                    HttpResponse.BodyHandlers.ofString());
            
            if (response.statusCode() == 200 && !response.body().isBlank()) {
                
                return mapper.readValue(response.body(), int.class);
            }
            
        } catch (IOException ex) {
            Logger.getLogger(DataGetRessource.class.getName()).log(Level.SEVERE, null, ex);
        } catch (InterruptedException ex) {
            Logger.getLogger(DataGetRessource.class.getName()).log(Level.SEVERE, null, ex);
        }
        return 0;
    }
    
    public RegionStat getEtudiantbyregion(String id){
        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(BASE_URL+"/etudiantbyregion/"+id))
                    .header("Content-Type", "application/json")
                    .GET()
                    .build();
            HttpResponse<String> response = client.send(
                    request,
                    HttpResponse.BodyHandlers.ofString());
            
            return mapper.readValue(response.body(), RegionStat.class);
            
        } catch (IOException ex) {
            Logger.getLogger(DataGetRessource.class.getName()).log(Level.SEVERE, null, ex);
        } catch (InterruptedException ex) {
            Logger.getLogger(DataGetRessource.class.getName()).log(Level.SEVERE, null, ex);
        }
        return null;
    }
    
    public Etablissement getEtablissementByUIA(String uia){
        
        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(BASE_URL+"/"+uia))
                    .header("Content-Type", "application/json")
                    .GET()
                    .build();
            HttpResponse<String> response;
            response = client.send(
                    request,
                    HttpResponse.BodyHandlers.ofString());
            return mapper.readValue(response.body(), Etablissement.class);
            
        } catch (IOException ex) {
            Logger.getLogger(DataGetRessource.class.getName()).log(Level.SEVERE, null, ex);
        } catch (InterruptedException ex) {
            Logger.getLogger(DataGetRessource.class.getName()).log(Level.SEVERE, null, ex);
        }
            
         return null;   
    }
    
}
