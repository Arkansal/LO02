package Jeu;

import Carte.Carte;

import java.io.Serializable;

public class Coup implements Serializable{
    private Carte carte;
    private TuileBorne tuile;
    private Joueur joueur;

    public Coup() {
    }

    public Coup(Carte carte, TuileBorne tuile, Joueur joueur) {
        this.carte = carte;
        this.tuile = tuile;
        this.joueur = joueur;
    }

    public Carte getCarte() {
        return this.carte;
    }

    public TuileBorne getBorne() {
        return this.tuile;
    }

    public Joueur getJoueur() {
        return this.joueur;
    }

    @Override
    public String toString() {
        return "Coup : " + this.joueur.getId() + " joue " + this.carte + " sur la borne " + this.tuile.getNumero();
    }
}
