/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.api.etablissement.resources;

import DAO.EtablissementDAO;
import DTO.EtablissementStat;
import Entity.Etablissement;
import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.HeaderParam;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

/**
 *
 * @author TYNDAL Lucas
 */
@Path("admin")
public class MiseAJour {
    private String key = "hsnjhgqs";
    private Algorithm algorithm = Algorithm.HMAC256(this.key);
    
    @GET
    @Path("GetTokenMJ")
    @Produces(MediaType.APPLICATION_JSON)
    public Response get_token(@HeaderParam("Authorization") String authHeader, @HeaderParam("username") String user){
        //On pourrais mettre ici la vérification de l'identité de la personne en récupérant un mot de passe et en
        //le comparant à une version hasser contenu dans une table utilisateur
        Algorithm algorithm = Algorithm.HMAC256(this.key);
        
        
        String token = JWT.create()
            .withIssuer("miseajour")
            .withClaim("username", user)
            .sign(algorithm);
        
        if (user == null || user.isBlank()) {
            return Response.status(Response.Status.BAD_REQUEST)
                .entity("Header username manquant")
                .build();
        }
        return Response.ok(token).build();
    }
    
    @PUT
    @Path("update/")
    @Produces("application/json")
    public Response updateEtablissement(EtablissementStat e,
            @HeaderParam("Authorization") String authHeader, 
            @HeaderParam("username") String user){
        
        String token = JWT.create()
            .withIssuer("miseajour")
            .withClaim("username", user)
            .sign(algorithm);
        
        String tokenUtilisateur = authHeader.replaceFirst("Bearer ", "");
        if(!token.equals(tokenUtilisateur)){
            Response.status(Response.Status.UNAUTHORIZED).entity("Mauvais token").build();
        }
        System.out.println("salut avanat update");
        EtablissementDAO.updateEleve(e);
        return Response.ok("mise à jour réaliser").build();
        
    }
    
    @DELETE
    @Path("delete/{id}")
    @Produces("application/json")
    public Response deleteEtablissement(@PathParam("id") String id,    
            @HeaderParam("Authorization") String authHeader, 
            @HeaderParam("username") String user){
        
        String token = JWT.create()
            .withIssuer("miseajour")
            .withClaim("username", user)
            .sign(algorithm);
        
        String tokenUtilisateur = authHeader.replaceFirst("Bearer ", "");
        if(!token.equals(tokenUtilisateur)){
            Response.status(Response.Status.UNAUTHORIZED).entity("Mauvais token").build();
        }
        
        
        if(EtablissementDAO.deleteEtablissement(id) == 1){
            return Response.ok("ressource suprimé").build();
        }
        
        return Response.serverError().build();
        
        
    }
    
}
