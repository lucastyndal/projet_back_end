/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.api.etablissement.resources;

import DAO.EtablissementDAO;
import DAO.RegionDAO;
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
@Path("etablissement")
public class getResources {
    
    @GET
    @Path("etudiantbyregion/{id}")
    @Produces("application/json")
    public Response getEtudiantByRegion(@PathParam("id") String id){
        if(id.equals("-1")){
            return Response.ok(RegionDAO.EtudiantByRegion()).build();
        }
        return Response.ok(RegionDAO.EtudiantByRegion(id)).build();
    }
    
    @GET
    @Path("")
    @Produces("application/json")
    public Response getEtablissement(){
        return Response.ok(EtablissementDAO.getpremier()).build();
    }
    
    @GET
    @Path("nbRessource")
    @Produces("application/json")
    public Response getNbRessource(){
        return Response.ok(EtablissementDAO.NbRessource()).build();
    }
    
    @GET
    @Path("region")
    @Produces("application/json")
    public Response getRegion(){
        return Response.ok(RegionDAO.getAllRegion()).build();
    }
    
    @GET
    @Path("parregion/{id}")
    @Produces("application/json")
    public Response etablissementparregion(@PathParam("id") String id){
        return Response.ok(EtablissementDAO.etabissementparregion(id)).build();
        
    }
    
    @GET
    @Path("{id}")
    @Produces("application/json")
    public Response getEtablissement(@PathParam("id") String id){
        return Response.ok(EtablissementDAO.getEtablissement(id)).build();
    }
    
}
