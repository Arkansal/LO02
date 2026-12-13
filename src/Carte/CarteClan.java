package Carte;

public class CarteClan extends Carte {
    private int numero;
    private Couleur couleur;

    public CarteClan(int i, Couleur c) {
        this.numero = i;
        this.couleur = c;
    }

    public int getNum() {
        return this.numero;
    }

    public void setNum(int i) {
        this.numero = i;
    }

    public Couleur getCouleur() {
        return this.couleur;
    }

    public void setCouleur(Couleur c) {
        this.couleur = c;
    }

    @Override
    public boolean peutAvoirValeur(int v) {
        return this.numero == v;
    }

    @Override
    public boolean peutAvoirCouleur(Couleur c) {
        return this.couleur == c;
    }

    @Override
    public String toString() {
        return this.couleur + " " + this.numero;
    }
}
