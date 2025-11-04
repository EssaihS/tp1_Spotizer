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
public class Playlist {
    private String nom;
    private Utilisateur proprietaire;
    private boolean publique;
    private titre titres;

    public Playlist(String nom, Utilisateur proprietaire, boolean publique, titre titres) {
        this.nom = nom;
        this.proprietaire = proprietaire;
        this.publique = publique;
        this.titres = titres;
    }

    public String getNom() {
        return nom;
    }

    public Utilisateur getProprietaire() {
        return proprietaire;
    }

    public boolean isPublique() {
        return publique;
    }

    public titre getTitres() {
        return titres;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setProprietaire(Utilisateur proprietaire) {
        this.proprietaire = proprietaire;
    }

    public void setPublique(boolean publique) {
        this.publique = publique;
    }

    public void setTitres(titre titres) {
        this.titres = titres;
    }
    
}
