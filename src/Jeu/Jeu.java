package Jeu;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeSet;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;

import Jeu.Strategies.Defensive;
import Jeu.Strategies.Humaine;
import Jeu.Strategies.Offensive;
import Pioche.PiocheClan;
import Pioche.PiocheTactique;
import Carte.Carte;
import Carte.CarteClan;
import Carte.CarteTactique;

public class Jeu implements Serializable {
    private static Jeu instance;
    private LinkedHashSet<TuileBorne> bornes = new LinkedHashSet<TuileBorne>();
    private ArrayList<Joueur> joueurs = new ArrayList<Joueur>();
    private PiocheClan piocheClan;
    private PiocheTactique piocheTactique;
    private transient Scanner scanner = new Scanner(System.in);
    private Joueur joueurActuel;
    private static final long serialVersionUID = 1L;
    private boolean partieDemarree = false;
    private boolean modeTactique = false;
    private ArrayList<Carte> defausse = new ArrayList<>();

    private Jeu() {
        instance = this;
        System.out.println("Choisissez le mode de jeu :");
        System.out.println("1 : Classique");
        System.out.println("2 : Tactique");
        int mode = 1;
        if (scanner.hasNextInt()) {
            mode = scanner.nextInt();
            scanner.nextLine();
        }
        this.modeTactique = (mode == 2);
        setUpJoueurs();
        this.joueurActuel = this.joueurs.getFirst();
        for (int i = 0; i < 9; i++) {
            this.bornes.add(new TuileBorne(i));
        }
        this.piocheClan = PiocheClan.getInstance();
        this.piocheTactique = PiocheTactique.getInstance();
    }

    public static Jeu getInstance() {
        if (instance == null) {
            instance = new Jeu();
            return instance;
        } else {
            return instance;
        }
    }

    public boolean isModeTactique() {
        return this.modeTactique;
    }

    public void lancer() {
        if (!this.partieDemarree) {
            this.piocheClan.melanger();
            this.piocheTactique.melanger();
            int nbCartes = this.modeTactique ? 7 : 6;
            for (Joueur j : this.joueurs) {
                j.piocherClan(nbCartes);
            }
            this.partieDemarree = true;
            System.out.println("============= Bienvenu dans votre Partie de Shotten totten =============");
        }

        while (true) {
            if (!peutJouer(this.joueurActuel)) {
                Joueur suivant = getJoueurSuivant(this.joueurActuel);
                if (!peutJouer(suivant)) {
                    System.out.println("Fin de partie : aucun coup possible, match nul.");
                    break;
                }
                this.joueurActuel = suivant;
                continue;
            }

            afficherPartie();
            this.joueurActuel.jouerTour();

            if (verifierVictoire(this.joueurActuel)) {
                afficherPartie();
                System.out.println("Victoire du Joueur " + this.joueurActuel.getId() + " !");
                break;
            }

            this.joueurActuel = getJoueurSuivant(this.joueurActuel);
            try {
                this.sauvegarder("sauvegarde.ser");
            } catch (Exception e) {
                System.out.println("Erreur lors de la sauvegarde automatique.");
            }
        }
    }

    public void pause() {
    }

    public void stop() {
    }

    public void defausser(Carte c) {
        if (c != null) {
            this.defausse.add(c);
        }
    }

    public ArrayList<Carte> getDefausse() {
        return this.defausse;
    }

    public void remettreSousPioche(Carte c) {
        if (c instanceof CarteTactique) {
            if (this.piocheTactique != null) {
                this.piocheTactique.ajouterSous((CarteTactique) c);
            }
        } else if (c instanceof CarteClan) {
            if (this.piocheClan != null) {
                this.piocheClan.ajouterSous((CarteClan) c);
            }
        }
    }

    public boolean verifierVictoire(Joueur j) {
        LinkedHashSet<TuileBorne> bornesControlees = j.getBornes();
        if (bornesControlees.size() >= 5) {
            return true;
        }
        TreeSet<Integer> numeros = new TreeSet<>();
        for (TuileBorne b : bornesControlees) {
            numeros.add(b.getNumero());
        }
        for (int n : numeros) {
            if (numeros.contains(n + 1) && numeros.contains(n + 2)) {
                return true;
            }
        }

        return false;
    }

    public void joueurSuivant(Joueur j) {
        j.jouerTour();
    }

    public boolean peutJouer(Joueur j) {
        if (j.getMain().isEmpty()) {
            return false;
        }
        for (TuileBorne b : this.bornes) {
            if (b.getControle() == null && !b.estPleine(j)) {
                return true;
            }
        }
        return false;
    }

    public void afficherPartie() {
        System.out.println("\n--- Etat de la partie ---");
        for (TuileBorne b : this.bornes) {
            System.out.println(b);
        }
        System.out.println(this.piocheClan);
        if (this.modeTactique) {
            System.out.println(this.piocheTactique);
        }
        System.out.println("Tour du Joueur " + this.joueurActuel.getId());
    }

    public void veuxRevendiquer(Joueur j) {
        System.out.println("Voulez vous revendiquer une Borne ?");
        System.out.println("1 : Oui");
        System.out.println("2 : Non");

        if (scanner.hasNextInt()) {
            int choix = scanner.nextInt();
            scanner.nextLine();

            switch (choix) {
                case 1:
                    revendiquerTuile(j);
                    break;
                case 2:
                    System.out.println("Ne revendique pas");
                    break;
                default:
                    System.out.println("Choix invalide, veuillez réessayer");
                    veuxRevendiquer(j);
                    break;
            }
        } else {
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
        for (TuileBorne t : bornes) {
            if (t.estRevendicable(j)) {
                tuiles.put(inc, t);
                System.out.println(inc + " : " + t);
                inc++;
            }
        }

        if (scanner.hasNextInt()) {
            int choix = scanner.nextInt();
            scanner.nextLine();
            if (choix == 0) {
                return;
            } else if (tuiles.containsKey(choix)) {
                TuileBorne tuile = tuiles.get(choix);
                tuile.revendiquer(j);
                if (tuile.getControle() == j) {
                    System.out.println("Borne " + tuile.getNumero() + " revendiquée !");
                } else {
                    System.out.println("Revendication échouée : combinaison insuffisante.");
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

    public void setUpJoueurs() {
        for (int i = 1; i <= 2; i++) {
            System.out.println("Choisissez le type du Joueur " + i);
            System.out.println("1 : Humain");
            System.out.println("2 : Bot offensif");
            System.out.println("3 : Bot defensif");
            addJoueur();
        }
    }

    public void addJoueur() {
        if (scanner.hasNextInt()) {
            int choix = scanner.nextInt();
            scanner.nextLine();
            switch (choix) {
                case 1:
                    this.joueurs.add(new Joueur(new Humaine()));
                    break;
                case 2:
                    this.joueurs.add(new Joueur(new Offensive()));
                    break;
                case 3:
                    this.joueurs.add(new Joueur(new Defensive()));
                    break;
                default:
                    System.out.println("Choix invalide, veuillez réessayer");
                    break;
            }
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

    public Scanner getScanner() {
        return this.scanner;
    }

    public boolean aBorneRevendiquable(Joueur j) {
        for (TuileBorne b : this.bornes) {
            if (b.estRevendicable(j)) {
                return true;
            }
        }
        return false;
    }

    private void readObject(ObjectInputStream in) throws IOException, ClassNotFoundException {
        in.defaultReadObject();
        this.scanner = new Scanner(System.in);
    }

    public void sauvegarder(String chemin) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(chemin))) {
            oos.writeObject(this);
        }
    }

    public static Jeu charger(String chemin) throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(chemin))) {
            Jeu jeuCharge = (Jeu) ois.readObject();
            instance = jeuCharge;
            return jeuCharge;
        }
    }
}
