/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package HTTP;

import DTO.EtablissementStat;
import Entity.DataEtablissement;
import Entity.Etablissement;
import com.fasterxml.jackson.core.JsonProcessingException;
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
public class DataEtablissementClient {
    
    private static final String BASE_URL = "http://localhost:8080/API-etablissement/resources/admin/";
    private final HttpClient client = HttpClient.newHttpClient();
    private final ObjectMapper mapper = new ObjectMapper();
    private String key;
   
    public DataEtablissementClient(){
        
    }
    //Get recoie la clef
    public void getKey() throws IOException, InterruptedException{
        HttpRequest request = HttpRequest.newBuilder()
            .uri(URI.create(BASE_URL + "GetToken"))
                .header("Content-Type", "application/json")
                .header("Authorization", "")
                .header("username", "admin")
            .GET()
            .build();
        
        HttpResponse<String> response = client.send(
            request,
            HttpResponse.BodyHandlers.ofString()
        );
        key = response.body();
    }
    
    //Post envoie des donné
    public boolean creer(DataEtablissement[] data)  {
        
        
        try {
            String json = mapper.writeValueAsString(data);
            HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL+"ajout"))
                .header("Content-Type", "application/json")
                .header("Authorization", key)
                .header("username", "admin")
                .POST(HttpRequest.BodyPublishers.ofString(json))
                .build();
            
            HttpResponse<String> response = client.send(
                request,
                HttpResponse.BodyHandlers.ofString());
            
            return response.statusCode() == 200;
            
        } catch (JsonProcessingException ex) {
            Logger.getLogger(DataEtablissementClient.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(DataEtablissementClient.class.getName()).log(Level.SEVERE, null, ex);
        } catch (InterruptedException ex) {
            Logger.getLogger(DataEtablissementClient.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        return false;
    }
    
    public void getKeyMJ() throws IOException, InterruptedException{
        HttpRequest request = HttpRequest.newBuilder()
            .uri(URI.create(BASE_URL + "GetTokenMJ"))
                .header("Content-Type", "application/json")
                .header("Authorization", "")
                .header("username", "admin")
            .GET()
            .build();
        
        HttpResponse<String> response = client.send(
            request,
            HttpResponse.BodyHandlers.ofString()
        );
        key = response.body();
    }
    
    public boolean delete(String uia){
        
        try {
            HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL+"delete/"+uia))
                .header("Content-Type", "application/json")
                .header("Authorization", key)
                .header("username", "admin")
                .DELETE()
                .build();
            
            HttpResponse<String> response = client.send(
                    request,
                    HttpResponse.BodyHandlers.ofString());
            if(response.statusCode() == 200){
                return true;
            }
        } catch (IOException ex) {
            Logger.getLogger(DataEtablissementClient.class.getName()).log(Level.SEVERE, null, ex);
        } catch (InterruptedException ex) {
            Logger.getLogger(DataEtablissementClient.class.getName()).log(Level.SEVERE, null, ex);
        }
        return false;
    }
    
    public boolean update(EtablissementStat e){
        String json;
        try {
            json = mapper.writeValueAsString(e);
            HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL+"update"))
                .header("Content-Type", "application/json")
                .header("Authorization", key)
                .header("username", "admin")
                .PUT(HttpRequest.BodyPublishers.ofString(json))
                .build();
            
            HttpResponse<String> response = client.send(
                request,
                HttpResponse.BodyHandlers.ofString());
            return true;
    }   catch (IOException ex) {
            Logger.getLogger(DataEtablissementClient.class.getName()).log(Level.SEVERE, null, ex);
        } catch (InterruptedException ex) {
            Logger.getLogger(DataEtablissementClient.class.getName()).log(Level.SEVERE, null, ex);
        }
        return false; 
        } 

}
