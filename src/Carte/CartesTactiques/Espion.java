package Carte.CartesTactiques;

import Carte.Couleur;

public class Espion extends CarteElite {

    public Espion() {
        super("Espion");
        this.numero = 7;
    }

    @Override
    public void appliquerEffet() {
        if (this.couleur == null) {
            this.couleur = demanderCouleur();
        }
        this.numero = 7;
    }

    @Override
    public boolean peutAvoirValeur(int v) {
        return v == 7;
    }

    @Override
    public boolean peutAvoirCouleur(Couleur c) {
        return c != null && this.couleur == c;
    }
}
