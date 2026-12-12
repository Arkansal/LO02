package Carte.CartesTactiques;

import Carte.CarteTactique;
import Carte.Couleur;

public class Joker extends CarteTactique {
    private int numero;
    private Couleur couleur;
    
    public Joker() {
        super("Joker");
    }

    public int getNumero() {
        return this.numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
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
        return this.numero == v;
    }

    @Override
    public boolean peutAvoirCouleur(Couleur c) {
        return c != null && this.couleur == c;
    }
}
