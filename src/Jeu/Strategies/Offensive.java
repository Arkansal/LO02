package Jeu.Strategies;

import java.util.ArrayList;
import java.util.LinkedHashSet;

import Carte.Carte;
import Carte.CarteClan;
import Jeu.Coup;
import Jeu.Joueur;
import Jeu.Strategie;
import Jeu.TuileBorne;

public class Offensive implements Strategie {

    @Override
    public Coup choisirCoup(ArrayList<Carte> main, LinkedHashSet<TuileBorne> bornes, Joueur j) {
        Carte meilleureCarte = main.get(0);
        int maxValeur = -1;
        for (Carte carte : main) {
            if (carte instanceof CarteClan) {
                int valeur = ((CarteClan) carte).getNum();
                if (valeur > maxValeur) {
                    maxValeur = valeur;
                    meilleureCarte = carte;
                }
            }
        }

        TuileBorne meilleureBorne = null;
        int maxCartes = -1;
        for (TuileBorne borne : bornes) {
            int nbCartes = borne.getCartes(j).size();
            if (borne.getControle() == null && !borne.estPleine(j) && nbCartes > maxCartes) {
                maxCartes = nbCartes;
                meilleureBorne = borne;
            }
        }

        return new Coup(meilleureCarte, meilleureBorne, j);
    }
}
