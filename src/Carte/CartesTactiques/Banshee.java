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

public class Banshee extends CarteTactique {

    public Banshee() {
        super("Banshee");
    }

    public void appliquerEffet() {
    }

    public void appliquerEffet(Joueur joueur, TuileBorne bornePreferee) {
        Jeu jeu = Jeu.getInstance();
        Joueur adversaire = jeu.getJoueurSuivant(joueur);
        TuileBorne cibleBorne = null;

        if (bornePreferee != null && !bornePreferee.estControlee() && !bornePreferee.getCartes(adversaire).isEmpty()) {
            cibleBorne = bornePreferee;
        } else {
            List<TuileBorne> bornesPossibles = new ArrayList<>();
            for (TuileBorne b : jeu.getBornes()) {
                if (!b.estControlee() && !b.getCartes(adversaire).isEmpty()) {
                    bornesPossibles.add(b);
                }
            }
            if (bornesPossibles.isEmpty()) {
                return;
            }
            if (joueur.getStrategie() instanceof Humaine) {
                Scanner sc = jeu.getScanner();
                System.out.println("Choisissez la borne adverse ciblee par Banshee :");
                for (int i = 0; i < bornesPossibles.size(); i++) {
                    System.out.println((i + 1) + " : " + bornesPossibles.get(i));
                }
                int idx = (sc.hasNextInt() ? sc.nextInt() : 1) - 1;
                if (sc.hasNextLine()) sc.nextLine();
                cibleBorne = (idx >= 0 && idx < bornesPossibles.size()) ? bornesPossibles.get(idx) : bornesPossibles.get(0);
            } else {
                cibleBorne = bornesPossibles.get(0);
            }
        }

        List<Carte> cartesAdv = cibleBorne.getCartes(adversaire);
        Carte carteCible;
        if (joueur.getStrategie() instanceof Humaine) {
            Scanner sc = jeu.getScanner();
            System.out.println("Choisissez la carte adverse a defausser :");
            for (int i = 0; i < cartesAdv.size(); i++) {
                System.out.println((i + 1) + " : " + cartesAdv.get(i));
            }
            int idx = (sc.hasNextInt() ? sc.nextInt() : 1) - 1;
            if (sc.hasNextLine()) sc.nextLine();
            carteCible = (idx >= 0 && idx < cartesAdv.size()) ? cartesAdv.get(idx) : cartesAdv.get(0);
        } else {
            carteCible = cartesAdv.get(0);
        }

        appliquerEffet(adversaire, cibleBorne, carteCible);
    }

    public boolean appliquerEffet(Joueur adversaire, TuileBorne borne, Carte carte) {
        if (adversaire == null || borne == null || carte == null || borne.estControlee()) {
            return false;
        }
        if (borne.retirerCarte(adversaire, carte)) {
            Jeu.getInstance().defausser(carte);
            return true;
        }
        return false;
    }
}
