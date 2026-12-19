/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.api.etablissement.resources;


import Entity.DataEtablissement;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.HeaderParam;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.MultivaluedMap;
import jakarta.ws.rs.core.Response;
import com.auth0.jwt.JWT;
import com.auth0.jwt.JWTVerifier;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.interfaces.DecodedJWT;
/**
 *
 * @author TYNDAL Lucas
 */
@Path("admin")
public class AjoutRessource {
    private String key = "njksqgnjk";
    private Algorithm algorithm = Algorithm.HMAC256(this.key);
    @GET
    public Response ping(){
        return Response
                .ok("ping Jakarta EE")
                .build();
    }
    
    @GET
    @Path("test/1")
    @Produces(MediaType.APPLICATION_JSON)
    public Response test_header_1(@HeaderParam("Authorization") String authHeader){
        
        System.out.println(authHeader);

        
        return Response.ok("authHeader").build();
    }
    
    @GET
    @Path("test/2")
    @Produces(MediaType.APPLICATION_JSON)
    public Response test_header_2(@HeaderParam("Authorization") String authHeader, @HeaderParam("username") String user){
        
        try {

                String token = authHeader.replace("Bearer ", "");

                Algorithm algorithm = Algorithm.HMAC256(this.key);

                JWTVerifier verifier = JWT.require(algorithm)
                                  .withIssuer("AJOUT")
                                  .withClaim("username", user)
                                  .build();

                DecodedJWT jwt = verifier.verify(token);

                return Response.ok("Utilisateur authentifié : " + user)
                       .build();

            } catch(Exception e) {
                return Response.status(Response.Status.UNAUTHORIZED)
                       .entity("Token invalide")
                       .build();
            }
    }
    
    @GET
    @Path("GetToken")
    @Produces(MediaType.APPLICATION_JSON)
    public Response get_token(@HeaderParam("Authorization") String authHeader, @HeaderParam("username") String user){
        //On pourrais mettre ici la vérification de l'identité de la personne en récupérant un mot de passe et en
        //le comparant à une version hasser contenu dans une table utilisateur       
        
        String token = JWT.create()
            .withIssuer("AJOUT")
            .withClaim("username", user)
            .sign(algorithm);
        
        if (user == null || user.isBlank()) {
            return Response.status(Response.Status.BAD_REQUEST)
                .entity("Header username manquant")
                .build();
        }
        return Response.ok(token).build();
    }
    
    @POST
    @Path("ajout")
    @Produces(MediaType.APPLICATION_JSON)
    public Response addRessource(
            @HeaderParam("Authorization") String authHeader, 
            @HeaderParam("username") String user,
            DataEtablissement[] data){
        
        String token = JWT.create()
            .withIssuer("AJOUT")
            .withClaim("username", user)
            .sign(algorithm);
        
        String tokenUtilisateur = authHeader.replaceFirst("Bearer ", "");
        if(!token.equals(tokenUtilisateur)){
            Response.status(Response.Status.UNAUTHORIZED).entity("Mauvais token").build();
        }
        
        if(data.length > 201){
            return Response.status(Response.Status.BAD_REQUEST)
                    .encoding("trop de donné taille>20")
                    .build();
        }
        for(DataEtablissement d : data){
            if(d!=null){
                d.ajoutBDD();
            }
            else{
                break;
            }
        }
        
        return Response.ok("donné ajouter en BDD").build();
    }
}
