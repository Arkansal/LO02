package Jeu;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Scanner;
import java.io.Serializable;

import Carte.Carte;
import Carte.CarteClan;
import Carte.CarteTactique;
import Carte.CartesTactiques.Banshee;
import Carte.CartesTactiques.ChasseurDeTetes;
import Carte.CartesTactiques.ColinMaillard;
import Carte.CartesTactiques.CombatDeBoue;
import Carte.CartesTactiques.Stratege;
import Carte.CartesTactiques.Traitre;
import Jeu.Strategies.Humaine;

public class Joueur implements Serializable {
    private static int compteur = 0;
    private int id;
    private ArrayList<Carte> main = new ArrayList<Carte>();
    private LinkedHashSet<TuileBorne> bornes = new LinkedHashSet<TuileBorne>();
    private Strategie strategie;
    private Jeu partie;
    private int nbTactiquesJouees = 0;

    public Joueur() {
        this(new Humaine());
    }

    public Joueur(Strategie strat) {
        this.id = ++compteur;
        this.strategie = strat;
        this.partie = Jeu.getInstance();
    }

    public int getId(){
        return this.id;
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

    public LinkedHashSet<TuileBorne> getBornes() {
        return this.bornes;
    }

    public int getNbTactiquesJouees() {
        return this.nbTactiquesJouees;
    }

    private boolean aCarteClanEnMain() {
        for (Carte c : this.main) {
            if (c instanceof CarteClan) {
                return true;
            }
        }
        return false;
    }

    public void jouerTour() {
        boolean humaine = this.strategie instanceof Humaine;
        if (humaine && Jeu.getInstance().aBorneRevendiquable(this)) {
            Jeu.getInstance().veuxRevendiquer(this);
        } else if (!humaine) {
            revendiquerAuto();
        }

        if (!this.main.isEmpty()) {
            if (!this.peutJouerTactique() && !aCarteClanEnMain()) {
                System.out.println("Aucune carte Clan jouable et limite Tactique atteinte : tour passe.");
            } else {
                Coup coup = this.strategie.choisirCoup(this.main, this.partie.getBornes(), this);
                while (coup.getCarte() instanceof CarteTactique && !this.peutJouerTactique()) {
                    System.out.println("Vous ne pouvez pas jouer plus d'une carte Tactique d'avance sur votre adversaire.");
                    coup = this.strategie.choisirCoup(this.main, this.partie.getBornes(), this);
                }
                this.poseCarte(coup);
            }
        }

        if (humaine && Jeu.getInstance().aBorneRevendiquable(this)) {
            Jeu.getInstance().veuxRevendiquer(this);
        } else if (!humaine) {
            revendiquerAuto();
        }

        if (this.partie.isModeTactique()) {
            boolean clanVide = this.partie.getPiocheClan().estVide();
            boolean tactiqueVide = this.partie.getPiocheTacitque().estVide();
            if (!clanVide && !tactiqueVide) {
                if (humaine) {
                    Scanner sc = this.partie.getScanner();
                    System.out.println("Dans quelle pioche voulez-vous piocher ?");
                    System.out.println("1 : Clan");
                    System.out.println("2 : Tactique");
                    int choix = 1;
                    if (sc.hasNextInt()) {
                        choix = sc.nextInt();
                        sc.nextLine();
                    }
                    if (choix == 2) {
                        piocherTactique(1);
                    } else {
                        piocherClan(1);
                    }
                } else {
                    piocherClan(1);
                }
            } else if (!clanVide) {
                piocherClan(1);
            } else if (!tactiqueVide) {
                piocherTactique(1);
            }
        } else {
            piocherClan(1);
        }
    }

    private void revendiquerAuto() {
        for (TuileBorne b : Jeu.getInstance().getBornes()) {
            if (b.estRevendicable(this)) {
                b.revendiquer(this);
            }
        }
    }

    public void reprendreCartes(TuileBorne borne) {
        if (borne.getControle() != null) {
            return;
        }
        ArrayList<Carte> cartes = new ArrayList<>(borne.getCartes(this));
        for (Carte c : cartes) {
            borne.retirerCarte(this, c);
            this.main.add(c);
        }
    }

    public void poseCarte(Coup coup) {
        if (coup != null && coup.getBorne() != null && coup.getCarte() != null) {
            Carte carte = coup.getCarte();
            if (carte instanceof ColinMaillard) {
                coup.getBorne().setColinMaillard(true);
                this.nbTactiquesJouees++;
                this.partie.defausser(carte);
            } else if (carte instanceof CombatDeBoue) {
                coup.getBorne().setCombatDeBoue(true);
                this.nbTactiquesJouees++;
                this.partie.defausser(carte);
            } else if (carte instanceof ChasseurDeTetes) {
                this.nbTactiquesJouees++;
                this.main.remove(carte);
                ((ChasseurDeTetes) carte).appliquerEffet();
            } else if (carte instanceof Stratege) {
                this.nbTactiquesJouees++;
                this.main.remove(carte);
                ((Stratege) carte).appliquerEffet(this, coup.getBorne());
                this.partie.defausser(carte);
            } else if (carte instanceof Banshee) {
                this.nbTactiquesJouees++;
                ((Banshee) carte).appliquerEffet(this, coup.getBorne());
                this.partie.defausser(carte);
            } else if (carte instanceof Traitre) {
                this.nbTactiquesJouees++;
                ((Traitre) carte).appliquerEffet(this, coup.getBorne());
                this.partie.defausser(carte);
            } else {
                if (carte instanceof CarteTactique) {
                    ((CarteTactique) carte).appliquerEffet();
                    this.nbTactiquesJouees++;
                }
                coup.getBorne().ajouterCarte(coup.getJoueur(), carte);
            }
            this.main.remove(carte);
        }
    }

    public boolean peutJouerTactique() {
        Joueur adversaire = this.partie.getJoueurSuivant(this);
        return this.nbTactiquesJouees <= adversaire.getNbTactiquesJouees();
    }

    public void piocherClan(int nbr) {
        for (int i = 0; i < nbr; i++) {
            Carte c = this.partie.getPiocheClan().piocher();
            if (c != null) {
                this.main.add(c);
            }
        }
    }

    public void piocherTactique(int nbr) {
        for (int i = 0; i < nbr; i++) {
            Carte c = this.partie.getPiocheTacitque().piocher();
            if (c != null) {
                this.main.add(c);
            }
        }
    }

    @Override
    public String toString() {
        String affichage = "Joueur " + this.id;
        if (!(strategie instanceof Humaine))
            affichage += " (" + this.strategie.getClass() + ")";
        affichage += "  Main: " + this.main;
        return affichage;
    }
}
