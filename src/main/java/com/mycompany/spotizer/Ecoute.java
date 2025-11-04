/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.spotizer;

/**
 *
 * @author hp
 */
public class Ecoute {
    private Utilisateur utilisateur;
	    private titre titre;
	    private boolean hd;
	    private double prixFacture;

    public Ecoute(Utilisateur utilisateur, titre titre, boolean hd, double prixFacture) {
        this.utilisateur = utilisateur;
        this.titre = titre;
        this.hd = hd;
        this.prixFacture = prixFacture;
    }

    public Utilisateur getUtilisateur() {
        return utilisateur;
    }

    public titre getTitre() {
        return titre;
    }

    public boolean isHd() {
        return hd;
    }

    public double getPrixFacture() {
        return prixFacture;
    }

    public void setUtilisateur(Utilisateur utilisateur) {
        this.utilisateur = utilisateur;
    }

    public void setTitre(titre titre) {
        this.titre = titre;
    }

    public void setHd(boolean hd) {
        this.hd = hd;
    }

    public void setPrixFacture(double prixFacture) {
        this.prixFacture = prixFacture;
    }
    
}
