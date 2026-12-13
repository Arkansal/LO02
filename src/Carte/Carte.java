package Carte;

import java.io.Serializable;

public abstract class Carte implements Serializable {
    public abstract String toString();

    public boolean peutAvoirValeur(int v) {
        return false;
    }

    public boolean peutAvoirCouleur(Couleur c) {
        return false;
    }
}
