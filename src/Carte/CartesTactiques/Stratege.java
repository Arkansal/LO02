package Carte.CartesTactiques;

import java.util.ArrayList;
import java.util.List;

import Carte.Carte;
import Carte.CarteTactique;
import Jeu.Joueur;
import Jeu.TuileBorne;

public class Stratege extends CarteTactique {

    public Stratege() {
        super("Stratege");
    }

    public void appliquerEffet() {
    }

    public void appliquerEffet(Joueur joueur, TuileBorne borne) {
        if (borne.getControle() != null) {
            return;
        }
        List<Carte> cartes = new ArrayList<>(borne.getCartes(joueur));
        for (Carte c : cartes) {
            borne.retirerCarte(joueur, c);
            joueur.getMain().add(c);
        }
    }
}
