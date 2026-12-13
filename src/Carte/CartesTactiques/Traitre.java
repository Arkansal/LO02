package Carte.CartesTactiques;

import Carte.Carte;
import Carte.CarteClan;
import Carte.CarteTactique;
import Jeu.Joueur;
import Jeu.TuileBorne;

public class Traitre extends CarteTactique {

    public Traitre() {
        super("Traitre");
    }

    public void appliquerEffet() {
    }

    public boolean appliquerEffet(Joueur joueur, Joueur adversaire, TuileBorne borneSource, Carte carte, TuileBorne borneDestination) {
        if (joueur == null || adversaire == null || borneSource == null || borneDestination == null || carte == null) {
            return false;
        }
        if (!(carte instanceof CarteClan)) {
            return false;
        }
        if (borneSource.estControlee() || borneDestination.estControlee()) {
            return false;
        }
        if (borneDestination.getCartes(joueur).size() >= borneDestination.getMaxCartes()) {
            return false;
        }
        if (borneSource.retirerCarte(adversaire, carte)) {
            return borneDestination.ajouterCarte(joueur, carte);
        }
        return false;
    }
}
