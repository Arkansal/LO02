package Carte.CartesTactiques;

import Carte.CarteTactique;
import Carte.Couleur;

public class Espion extends CarteTactique {
    private Couleur couleur;
    
    public Espion() {
        super("Espion");
    }

    public Couleur getCouleur() {
        return this.couleur;
    }

    public void setCouleur(Couleur couleur) {
        this.couleur = couleur;
    }

    public void appliquerEffet() {
        //TODO : Ajouter Effet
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
