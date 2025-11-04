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
public class Album {
    private String nom;
    private String visuel;
    private artiste artistePrincipal;
    private List<titre> titres;

    public Album(String nom, String visuel, artiste artistePrincipal, List<titre> titres) {
        this.nom = nom;
        this.visuel = visuel;
        this.artistePrincipal = artistePrincipal;
        this.titres = titres;
    }

    public String getNom() {
        return nom;
    }

    public String getVisuel() {
        return visuel;
    }

    public artiste getArtistePrincipal() {
        return artistePrincipal;
    }

    public List<titre> getTitres() {
        return titres;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setVisuel(String visuel) {
        this.visuel = visuel;
    }

    public void setArtistePrincipal(artiste artistePrincipal) {
        this.artistePrincipal = artistePrincipal;
    }

    public void setTitres(List<titre> titres) {
        this.titres = titres;
    }
    
}
