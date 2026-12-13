package Carte.CartesTactiques;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import Carte.Carte;
import Carte.CarteTactique;
import Jeu.Jeu;
import Jeu.Joueur;
import Jeu.TuileBorne;
import Jeu.Strategies.Humaine;

public class Stratege extends CarteTactique {

    public Stratege() {
        super("Stratege");
    }

    public void appliquerEffet() {
    }

    public void appliquerEffet(Joueur joueur, TuileBorne borne) {
        if (borne == null || borne.estControlee()) {
            return;
        }
        List<Carte> cartes = borne.getCartes(joueur);
        if (cartes.isEmpty()) {
            return;
        }

        Carte choisie;
        if (joueur.getStrategie() instanceof Humaine) {
            Scanner sc = Jeu.getInstance().getScanner();
            System.out.println("Choisissez une carte a deplacer ou defausser :");
            for (int i = 0; i < cartes.size(); i++) {
                System.out.println((i + 1) + " : " + cartes.get(i));
            }
            int idx = (sc.hasNextInt() ? sc.nextInt() : 0) - 1;
            if (sc.hasNextLine()) sc.nextLine();
            if (idx < 0 || idx >= cartes.size()) {
                return;
            }
            choisie = cartes.get(idx);
        } else {
            choisie = cartes.get(0);
        }

        borne.retirerCarte(joueur, choisie);

        List<TuileBorne> cibles = new ArrayList<>();
        for (TuileBorne b : Jeu.getInstance().getBornes()) {
            if (b != borne && !b.estControlee() && b.getCartes(joueur).size() < b.getMaxCartes()) {
                cibles.add(b);
            }
        }

        if (joueur.getStrategie() instanceof Humaine) {
            Scanner sc = Jeu.getInstance().getScanner();
            System.out.println("0 : Defausser la carte");
            for (int i = 0; i < cibles.size(); i++) {
                System.out.println((i + 1) + " : Deplacer vers Borne " + cibles.get(i).getNumero());
            }
            int choix = sc.hasNextInt() ? sc.nextInt() : 0;
            if (sc.hasNextLine()) sc.nextLine();
            if (choix >= 1 && choix <= cibles.size()) {
                cibles.get(choix - 1).ajouterCarte(joueur, choisie);
            } else {
                Jeu.getInstance().defausser(choisie);
            }
        } else {
            if (!cibles.isEmpty()) {
                cibles.get(0).ajouterCarte(joueur, choisie);
            } else {
                Jeu.getInstance().defausser(choisie);
            }
        }
    }
}
