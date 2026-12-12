package Carte;

public abstract class Carte {
    public String toString() {
        return "TEST";
    }

    public boolean peutAvoirValeur(int v) {
        return false;
    }

    public boolean peutAvoirCouleur(Couleur c) {
        return false;
    }
}
