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
public class artiste {
    private String nom;
    private double soldeRecu;
    private List<titre> titres;
    
    public artiste(String nom, double soldeRecu, titre titre) {
        this.nom = nom;
        this.soldeRecu = soldeRecu;
        this.titres = titres;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setSoldeRecu(double soldeRecu) {
        this.soldeRecu = soldeRecu;
    }

    public void setTitre(titre titre) {
        this.titres = titres;
    }

    public String getNom() {
        return nom;
    }

    public double getSoldeRecu() {
        return soldeRecu;
    }

    public List<titre> getTitres() {
        return titres;
    }

    
    
    
}
