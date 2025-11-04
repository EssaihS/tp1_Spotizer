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
public class titre {
    private String titre;
    private int minutes;
    private int tempo;
    private styleMesucal style;
    private artiste artiste;
    private Album album;
    private boolean attentePub;

     public titre(String titre, int minutes, int tempo, styleMesucal style, artiste artiste, Album album, boolean attentePub) {
        this.titre = titre;
        this.minutes = minutes;
        this.tempo = tempo;
        this.style = style;
        this.artiste = artiste;
        this.album = album;
        this.attentePub = attentePub;
    }
    
    
    public String getTitre() {
        return titre;
    }

    public int getMinutes() {
        return minutes;
    }

    public int getTempo() {
        return tempo;
    }

    public styleMesucal getStyle() {
        return style;
    }

    public artiste getArtiste() {
        return artiste;
    }

    public Album getAlbum() {
        return album;
    }

    public boolean isAttentePub() {
        return attentePub;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public void setMinutes(int minutes) {
        this.minutes = minutes;
    }

    public void setTempo(int tempo) {
        this.tempo = tempo;
    }

    public void setStyle(styleMesucal style) {
        this.style = style;
    }

    public void setArtiste(artiste artiste) {
        this.artiste = artiste;
    }

    public void setAlbum(Album album) {
        this.album = album;
    }

    public void setAttentePub(boolean attentePub) {
        this.attentePub = attentePub;
    }

   
    
    
}
