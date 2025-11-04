/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.spotizer;

import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author hp
 */
public class Utilisateur {
    private String nom;
    private String email;
    private List<Ecoute> ecoutes;
    private List<Playlist> playlists;
    private double soldeAPayer;

    public Utilisateur(String nom, String email, List<Ecoute> ecoutes, List<Playlist> playlists, double soldeAPayer) {
        this.nom = nom;
        this.email = email;
        this.ecoutes = ecoutes;
        this.playlists = playlists;
        this.soldeAPayer = soldeAPayer;
    }

    public String getNom() {
        return nom;
    }

    public String getEmail() {
        return email;
    }

    public List<Ecoute> getEcoutes() {
        return ecoutes;
    }

    public List<Playlist> getPlaylists() {
        return playlists;
    }

    public double getSoldeAPayer() {
        return soldeAPayer;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setEcoutes(List<Ecoute> ecoutes) {
        this.ecoutes = ecoutes;
    }

    public void setPlaylists(List<Playlist> playlists) {
        this.playlists = playlists;
    }

    public void setSoldeAPayer(double soldeAPayer) {
        this.soldeAPayer = soldeAPayer;
    }
    
}
