package Jeu.Strategies;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Scanner;


import Carte.Carte;
import Carte.CarteClan;
import Carte.Couleur;
import Carte.CartesTactiques.CarteElite;
import Carte.CartesTactiques.ChasseurDeTetes;
import Carte.CartesTactiques.Espion;
import Carte.CartesTactiques.Joker;
import Carte.CartesTactiques.PorteBouclier;
import Jeu.Coup;
import Jeu.Jeu;
import Jeu.Joueur;
import Jeu.Strategie;
import Jeu.TuileBorne;

public class Humaine implements Strategie {

    @Override
    public Coup choisirCoup(ArrayList<Carte> main, LinkedHashSet<TuileBorne> bornes, Joueur j) {
        Scanner scanner = Jeu.getInstance().getScanner();

        Carte carteChoisie = choisirCarte(main, scanner);
        TuileBorne borneChoisie;
        if (carteChoisie instanceof ChasseurDeTetes) {
            borneChoisie = bornes.iterator().next();
        } else {
            boolean besoinPlace = (carteChoisie instanceof CarteClan || carteChoisie instanceof CarteElite);
            borneChoisie = choisirBorne(bornes, scanner, j, besoinPlace);
        }
        if (carteChoisie == null || borneChoisie == null) {
            return choisirCoup(main, bornes, j);
        }

        choisirValeursCarteTactique(carteChoisie, scanner);

        return new Coup(carteChoisie, borneChoisie, j);
    }

    private void choisirValeursCarteTactique(Carte carte, Scanner scanner) {
        if (carte instanceof Joker) {
            Joker joker = (Joker) carte;
            joker.setNumero(choisirValeur(1, 9, scanner));
            joker.setCouleur(choisirCouleur(scanner));
        } else if (carte instanceof PorteBouclier) {
            PorteBouclier porteBouclier = (PorteBouclier) carte;
            porteBouclier.setNumero(choisirValeur(1, 3, scanner));
            porteBouclier.setCouleur(choisirCouleur(scanner));
        } else if (carte instanceof Espion) {
            Espion espion = (Espion) carte;
            espion.setCouleur(choisirCouleur(scanner));
        }
    }

    private int choisirValeur(int min, int max, Scanner scanner) {
        System.out.println("Quelle valeur voulez-vous donner à cette carte (" + min + " à " + max + ") ?");

        while (true) {
            if (scanner.hasNextInt()) {
                int choix = scanner.nextInt();
                scanner.nextLine();
                if (choix >= min && choix <= max) {
                    return choix;
                }
            } else if (scanner.hasNextLine()) {
                scanner.nextLine();
            } else {
                throw new IllegalStateException("Flux d'entrée fermé avant la sélection d'une valeur.");
            }
            System.out.println("Choix non valide, veuillez réessayer");
        }
    }

    private Couleur choisirCouleur(Scanner scanner) {
        Couleur[] couleurs = Couleur.values();
        System.out.println("Quelle couleur voulez-vous donner à cette carte ?");
        for (int i = 1; i <= couleurs.length; i++) {
            System.out.println(i + " : " + couleurs[i - 1]);
        }

        while (true) {
            if (scanner.hasNextInt()) {
                int choix = scanner.nextInt();
                scanner.nextLine();
                if (choix >= 1 && choix <= couleurs.length) {
                    return couleurs[choix - 1];
                }
            } else if (scanner.hasNextLine()) {
                scanner.nextLine();
            } else {
                throw new IllegalStateException("Flux d'entrée fermé avant la sélection d'une couleur.");
            }
            System.out.println("Choix non valide, veuillez réessayer");
        }
    }

    private Carte choisirCarte(ArrayList<Carte> main, Scanner scanner) {
        System.out.println("Quelle carte voulez-vous jouer ?");
        for (int i = 1; i <= main.size(); i++) {
            System.out.println(i + " : " + main.get(i - 1));
        }

        while (true) {
            if (scanner.hasNextInt()) {
                int choix = scanner.nextInt();
                scanner.nextLine();
                if (choix >= 1 && choix <= main.size()) {
                    Carte choisie = main.get(choix - 1);
                    System.out.println("Carte sélectionnée : " + choisie);
                    return choisie;
                }
            } else if (scanner.hasNextLine()) {
                scanner.nextLine();
            } else {
                throw new IllegalStateException("Flux d'entrée fermé avant la sélection d'une carte.");
            }
            System.out.println("Choix non valide, veuillez réessayer");
        }
    }

    private TuileBorne choisirBorne(LinkedHashSet<TuileBorne> bornes, Scanner scanner, Joueur j, boolean besoinPlace) {
        ArrayList<TuileBorne> bornesOptions = new ArrayList<>();
        for (TuileBorne b : bornes) {
            if (b.getControle() == null && (!besoinPlace || !b.estPleine(j))) {
                bornesOptions.add(b);
            }
        }
        if (bornesOptions.isEmpty()) {
            return null;
        }

        while (true) {
            System.out.println("Sur quelle borne voulez-vous jouer ?");
            for (int i = 1; i <= bornesOptions.size(); i++) {
                System.out.println(i + " : " + bornesOptions.get(i - 1));
            }

            if (scanner.hasNextInt()) {
                int choix = scanner.nextInt();
                scanner.nextLine();
                if (choix >= 1 && choix <= bornesOptions.size()) {
                    TuileBorne choisie = bornesOptions.get(choix - 1);
                    System.out.println("Borne sélectionnée : " + choisie);
                    return choisie;
                }
            } else if (scanner.hasNextLine()) {
                scanner.nextLine();
            } else {
                throw new IllegalStateException("Flux d'entrée fermé avant la sélection d'une borne.");
            }
            System.out.println("Choix non valide, veuillez réessayer");
        }
    }
}
