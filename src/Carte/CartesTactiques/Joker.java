package Carte.CartesTactiques;

import Carte.Couleur;

public class Joker extends CarteElite {

    public Joker() {
        super("Joker");
    }

    @Override
    public void appliquerEffet() {
        if (this.couleur == null) {
            this.couleur = demanderCouleur();
        }
        if (this.numero <= 0) {
            this.numero = demanderNumero(1, 9);
        }
    }

    @Override
    public boolean peutAvoirValeur(int v) {
        return this.numero == v;
    }

    @Override
    public boolean peutAvoirCouleur(Couleur c) {
        return c != null && this.couleur == c;
    }
}
