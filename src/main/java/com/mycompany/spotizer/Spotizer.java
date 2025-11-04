package com.mycompany.spotizer;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Spotizer {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        styleMesucal rap = new styleMesucal("Rap");
        artiste drake = new artiste("Drake", 0.0, null);

        List<titre> titresAlbum = new ArrayList<>();
        Album album1 = new Album("Scorpion", "scorpion.jpg", drake, titresAlbum);

        titre godsPlan = new titre("God's Plan", 4, 78, rap, drake, album1, false);
        titre nonstop = new titre("Nonstop", 3, 80, rap, drake, album1, true);

        album1.getTitres().add(godsPlan);
        album1.getTitres().add(nonstop);

        Utilisateur user = new Utilisateur("Salma", "salmaessaih@mail.com", new ArrayList<>(), new ArrayList<>(), 0.0);

        Ecoute ec1 = new Ecoute(user, godsPlan, true, 1.5);
        user.getEcoutes().add(ec1);
        user.setSoldeAPayer(user.getSoldeAPayer() + ec1.getPrixFacture());

        System.out.println("Ecoute : " + ec1.getTitre().getTitre());
        System.out.println("Solde : " + user.getSoldeAPayer() + "euro");

        drake.setTitre(nonstop);

        System.out.println("Titre ajoute : " + nonstop.getTitre());

        System.out.print("Nom nouvel utilisateur: ");
        String nomNew = sc.nextLine();
        System.out.print("Email nouvel utilisateur: ");
        String emailNew = sc.nextLine();

        Utilisateur nouvelUser = new Utilisateur(nomNew, emailNew, new ArrayList<>(), new ArrayList<>(), 0.0);

        System.out.println("Nouvel utilisateur : " + nouvelUser.getNom() + " - " + nouvelUser.getEmail());

        List<titre> multiPlaylist = new ArrayList<>();
        multiPlaylist.add(godsPlan);
        multiPlaylist.add(nonstop);

        Playlist pSimple = new Playlist("RapHits", user, true, godsPlan);
        user.getPlaylists().add(pSimple);

        System.out.println("Playlist : " + pSimple.getNom());
        for (titre t : multiPlaylist) System.out.println("- " + t.getTitre());

        System.out.println("Album : " + album1.getNom());
        for (titre t : album1.getTitres()) System.out.println("* " + t.getTitre());

        System.out.println("Ecoutes :");
        for (Ecoute e : user.getEcoutes())
            System.out.println("- " + e.getTitre().getTitre() + " | " + e.getPrixFacture() + "€");

        sc.close();
    }
}
