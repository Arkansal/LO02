package Jeu.Strategies;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Scanner;

import Carte.Carte;
import Jeu.Coup;
import Jeu.Jeu;
import Jeu.Joueur;
import Jeu.Strategie;
import Jeu.TuileBorne;

public class Humaine implements Strategie {

    private static final int MAX_CARTES_PAR_BORNE = 3;

    @Override
    public Coup choisirCoup(ArrayList<Carte> main, LinkedHashSet<TuileBorne> bornes, Joueur j) {
        Scanner scanner = Jeu.getInstance().getScanner();

        Carte carteChoisie = choisirCarte(main, scanner);
        TuileBorne borneChoisie = choisirBorne(bornes, scanner, j);
        if(carteChoisie == null || borneChoisie == null) {
            choisirCoup(main, bornes, j);
        }

        return new Coup(carteChoisie, borneChoisie, j);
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

    private TuileBorne choisirBorne(LinkedHashSet<TuileBorne> bornes, Scanner scanner, Joueur j) {
        ArrayList<TuileBorne> bornesOptions = new ArrayList<>(bornes);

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
                    if (choisie.estPleine(j)) {
                        System.out.println("Cette borne a déjà " + MAX_CARTES_PAR_BORNE + " cartes, choisissez-en une autre.");
                        continue;
                    }
                    System.out.println("Borne sélectionnée : " + choisie);
                    return choisie;
                }
            } else if (scanner.hasNextLine()) {
                scanner.nextLine();
            }
            System.out.println("Choix non valide, veuillez réessayer");
        }
    }
}
