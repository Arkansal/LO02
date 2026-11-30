package Jeu;

import java.util.ArrayList;
import java.util.LinkedHashSet;

import Carte.Carte;
import Jeu.Strategies.Humaine;

public class Joueur {
    private static int compteur = 0;
    private int id;
    private ArrayList<Carte> main = new ArrayList<Carte>();
    private LinkedHashSet<TuileBorne> bornes = new LinkedHashSet<TuileBorne>();
    private Strategie strategie;
    private Jeu partie;

    public Joueur() {
        this(new Humaine());
    }

    public Joueur(Strategie strat) {
        this.id = ++compteur;
        this.strategie = strat;
        this.partie = Jeu.getInstance();
    }

    public ArrayList<Carte> getMain() {
        return this.main;
    }

    public void setStrategie(Strategie strat) {
        this.strategie = strat;
    }

    public Strategie getStrategie() {
        return this.strategie;
    }


    public Jeu getPartie() {
        return this.partie;
    }

    public void jouerTour() {

    }

    public void poseCarte() {
        Coup coup = this.strategie.choisirCoup(this.main, this.bornes);
        coup.getBorne().AjouterCarte(coup.getJoueur(), coup.getCarte());
    }

    public void piocherClan(int nbr) {
        for(int i = 0; i < nbr; i++) {
            this.main.add(this.partie.getPiocheClan().piocher());
        }
    }

    public void piocherTactique(int nbr) {
        for(int i = 0; i < nbr; i++) {
            this.main.add(this.partie.getPiocheTacitque().piocher());
        }
    }
}
