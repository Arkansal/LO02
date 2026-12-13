package Carte.CartesTactiques;

import java.util.Scanner;
import Carte.Carte;
import Carte.CarteTactique;
import Jeu.Jeu;
import Jeu.Joueur;
import Jeu.Strategies.Humaine;

public class ChasseurDeTetes extends CarteTactique {

    public ChasseurDeTetes() {
        super("Chasseur de Tetes");
    }

    @Override
    public void appliquerEffet() {
        Jeu jeu = Jeu.getInstance();
        Joueur j = jeu.getJoueurActuel();
        if (j == null) {
            return;
        }
        if (j.getStrategie() instanceof Humaine) {
            Scanner sc = jeu.getScanner();
            for (int i = 0; i < 3; i++) {
                System.out.println("Pioche " + (i + 1) + "/3 : 1 = Clan, 2 = Tactique");
                int choix = sc.hasNextInt() ? sc.nextInt() : 1;
                if (sc.hasNextLine()) sc.nextLine();
                if (choix == 2 && !jeu.getPiocheTactique().estVide()) {
                    j.piocherTactique(1);
                } else if (!jeu.getPiocheClan().estVide()) {
                    j.piocherClan(1);
                } else if (!jeu.getPiocheTactique().estVide()) {
                    j.piocherTactique(1);
                }
            }
            for (int i = 0; i < 2; i++) {
                if (j.getMain().isEmpty()) {
                    break;
                }
                System.out.println("Choisissez la carte a remettre sous la pioche (" + (i + 1) + "/2) :");
                for (int k = 0; k < j.getMain().size(); k++) {
                    System.out.println((k + 1) + " : " + j.getMain().get(k));
                }
                int idx = (sc.hasNextInt() ? sc.nextInt() : 1) - 1;
                if (sc.hasNextLine()) sc.nextLine();
                if (idx >= 0 && idx < j.getMain().size()) {
                    Carte c = j.getMain().remove(idx);
                    jeu.remettreSousPioche(c);
                } else {
                    Carte c = j.getMain().remove(0);
                    jeu.remettreSousPioche(c);
                }
            }
        } else {
            for (int i = 0; i < 3; i++) {
                if (!jeu.getPiocheClan().estVide()) {
                    j.piocherClan(1);
                } else if (!jeu.getPiocheTactique().estVide()) {
                    j.piocherTactique(1);
                }
            }
            for (int i = 0; i < 2; i++) {
                if (!j.getMain().isEmpty()) {
                    Carte c = j.getMain().remove(0);
                    jeu.remettreSousPioche(c);
                }
            }
        }
        jeu.defausser(this);
    }
}
