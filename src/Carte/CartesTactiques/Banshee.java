package Carte.CartesTactiques;

import Carte.Carte;
import Carte.CarteTactique;
import Jeu.Jeu;
import Jeu.Joueur;
import Jeu.TuileBorne;

public class Banshee extends CarteTactique {

    public Banshee() {
        super("Banshee");
    }

    public void appliquerEffet() {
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
