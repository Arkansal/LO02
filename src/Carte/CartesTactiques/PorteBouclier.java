package Carte.CartesTactiques;

import Carte.Couleur;

public class PorteBouclier extends CarteElite {

    public PorteBouclier() {
        super("Porte-Bouclier");
    }

    @Override
    public void appliquerEffet() {
        if (this.couleur == null) {
            this.couleur = demanderCouleur();
        }
        if (this.numero <= 0) {
            this.numero = demanderNumero(1, 3);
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
