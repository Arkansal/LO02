package Jeu;

import java.util.ArrayList;
import Carte.Carte;

public class TuileBorne {
    private int numero;
    private Joueur controle = null;
    private ArrayList<Carte> CarteJoueur1;
    private ArrayList<Carte> CarteJoueur2;

    public TuileBorne(int n) {
        this.numero = n;
    }

    public boolean AjouterCarte(Joueur j, Carte c) {
        return true;
    }

    public boolean estRevendicable(Joueur j) {
        return true;
    }

    public Joueur comparerCombinaison() {
        return new Joueur();
    }

    public void revendiquer(Joueur j) {
            
    }
}
