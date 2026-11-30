package Jeu;

import java.util.ArrayList;
import java.util.LinkedHashSet;

import Pioche.PiocheClan;
import Pioche.PiocheTactique;

public class Jeu {
    private static Jeu instance;
    private LinkedHashSet<TuileBorne> bornes = new LinkedHashSet<TuileBorne>();
    private ArrayList<Joueur> joueurs = new ArrayList<Joueur>();
    private PiocheClan piocheClan;
    private PiocheTactique piocheTactique;

    private Jeu() {
        for(int i = 0; i <= 2; i++) {
            this.joueurs.add(new Joueur());
        }
        for(int i = 0; i <= 9; i++) {
            this.bornes.add(new TuileBorne(i));
        }
        this.piocheClan = PiocheClan.getInstance();
        this.piocheTactique = PiocheTactique.getInstance();
    }

    public static Jeu getInstance() {
        if(instance == null) {
            instance = new Jeu();
            return instance;
        }
        else {
            return instance;
        }
    }

    public void lancer() {}

    public void pause() {}

    public void stop() {}

    public Joueur verifierVictoire() { return new Joueur(); }

    public void joueurSuivant() {}

    public PiocheClan getPiocheClan() {
        return this.piocheClan;
    }

    public PiocheTactique getPiocheTacitque() {
        return this.piocheTactique;
    }
}
