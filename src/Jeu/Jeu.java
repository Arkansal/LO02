package Jeu;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Scanner;

import Jeu.Strategies.Humaine;
import Pioche.PiocheClan;
import Pioche.PiocheTactique;

public class Jeu {
    private static Jeu instance;
    private LinkedHashSet<TuileBorne> bornes = new LinkedHashSet<TuileBorne>();
    private ArrayList<Joueur> joueurs = new ArrayList<Joueur>();
    private PiocheClan piocheClan;
    private PiocheTactique piocheTactique;
    private Scanner scanner = new Scanner(System.in);
    private Joueur joueurActuel;

    private Jeu() {
        instance = this;
        for(int i = 0; i < 2; i++) {
            this.joueurs.add(new Joueur(new Humaine()));
        }
        this.joueurActuel = this.joueurs.getFirst();
        for(int i = 0; i < 9; i++) {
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

    public void lancer() {
        this.piocheClan.melanger();
        this.piocheTactique.melanger();
        for(Joueur j : this.joueurs) {
            j.piocherClan(6);
        }
        // TODO : Demander e choix de stratégie du deuxième joueur
        this.joueurActuel.jouerTour();
    }

    public void pause() {}

    public void stop() {}

    public boolean verifierVictoire(Joueur j) { return false; }

    public void joueurSuivant(Joueur j) {
        j.jouerTour();
    }

    public void afficherPartie() {
        //TODO : Afficher l'état de la partie avec le syteme
    }

    public void veuxRevendiquer(Joueur j) {
        System.out.println("Voulez vous revendiquer une Borne ?");
        System.out.println("1 : Oui");
        System.out.println("2 : Non");

        if(scanner.hasNextInt()) {
            int choix = scanner.nextInt();
            scanner.nextLine();

            switch(choix) {
                case 1 :
                     revendiquerTuile(j);
                     break;
                case 2 : 
                    System.out.println("Ne revendique pas");
                    break;
                default:
                    System.out.println("Choix invalide, veuillez réessayer");
                    veuxRevendiquer(j);
                    break;
            }
        }
        else {
            System.out.println("Erreur, veuillez rentrer un nombre");
            scanner.nextLine();
            veuxRevendiquer(j);
        }
    }

    public void revendiquerTuile(Joueur j) {
        System.out.println("Quelle borne souhaitez vous revendiquer");
        System.out.println("0 : Aucune");
        int inc = 1;
        Map<Integer, TuileBorne> tuiles = new HashMap<Integer, TuileBorne>();
        for(TuileBorne t : bornes) {
            tuiles.put(inc, t);
            System.out.println(inc + " : Borne " + t.getNumero());
            inc++;
        }

        if(scanner.hasNextInt()) {
            int choix = scanner.nextInt();
            scanner.nextLine();
            if (choix == 0) {
            } else if (tuiles.containsKey(choix)) {
                TuileBorne tuile = tuiles.get(choix);
                if (tuile.estRevendicable(j)) {
                    tuile.revendiquer(j);
                    System.out.println("Borne " + tuile.getNumero() + " revendiquée !");
                } else {
                    System.out.println("Cette borne ne peut pas être revendiquée !");
                }
            } else {
                System.out.println("Veuillez rentrer un nombre valide");
                revendiquerTuile(j);
            }
        } else {
            System.out.println("Erreur, veuillez rentrer un nombre");
            scanner.nextLine();
            revendiquerTuile(j);
        }
    }

    public PiocheClan getPiocheClan() {
        return this.piocheClan;
    }

    public PiocheTactique getPiocheTactique() {
        return this.piocheTactique;
    }

    public PiocheTactique getPiocheTacitque() {
        return this.piocheTactique;
    }

    public void setJoueurActuel(Joueur j) {
        this.joueurActuel = j;
    }

    public Joueur getJoueurActuel() {
        return this.joueurActuel;
    }

    public Joueur getJoueurSuivant(Joueur j) {
        int index = this.joueurs.indexOf(j);
        return this.joueurs.get((index + 1) % this.joueurs.size());
    }   

    public LinkedHashSet<TuileBorne> getBornes() {
        return this.bornes;
    }
}
