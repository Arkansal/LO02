package Jeu.Strategies;

import java.util.ArrayList;
import java.util.LinkedHashSet;

import Carte.Carte;
import Carte.CarteClan;
import Jeu.Coup;
import Jeu.Jeu;
import Jeu.Joueur;
import Jeu.Strategie;
import Jeu.TuileBorne;

public class Defensive implements Strategie {

    @Override
    public Coup choisirCoup(ArrayList<Carte> main, LinkedHashSet<TuileBorne> bornes) {
        Jeu jeu = Jeu.getInstance();
        Joueur joueur = jeu.getJoueurActuel();
        Joueur adversaire = jeu.getJoueurSuivant(joueur);

        TuileBorne meilleureBorne = null;
        int maxCartesAdversaire = -1;
        for (TuileBorne borne : bornes) {
            if (borne.getControle() == null && borne.getCartes(joueur).size() < 3) {
                int nbCartesAdv = borne.getCartes(adversaire).size();
                if (nbCartesAdv > maxCartesAdversaire) {
                    maxCartesAdversaire = nbCartesAdv;
                    meilleureBorne = borne;
                }
            }
        }

        Carte carteChoisie = main.get(0);
        boolean menace = maxCartesAdversaire > 0;
        int valeurRef = menace ? -1 : Integer.MAX_VALUE;

        for (Carte carte : main) {
            if (carte instanceof CarteClan) {
                int valeur = ((CarteClan) carte).getNum();
                if ((menace && valeur > valeurRef) || (!menace && valeur < valeurRef)) {
                    valeurRef = valeur;
                    carteChoisie = carte;
                }
            }
        }

        return new Coup(carteChoisie, meilleureBorne, joueur);
    }
}
