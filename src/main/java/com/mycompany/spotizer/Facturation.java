/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.spotizer;

/**
 *
 * @author hp
 */
public class Facturation {

	public static double calculerPrixEcoute(int dureeMinutes, boolean hd) {
	    double prix; 

	   
	    double prixPar5Minutes = 0.02;
	    if (hd) {
	        prixPar5Minutes = 0.03;
	    }

	    
	    int tranches = (int) Math.ceil((double) dureeMinutes / 5);


	    prix = tranches * prixPar5Minutes;

	    return prix;
	}


}
