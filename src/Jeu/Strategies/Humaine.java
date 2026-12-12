package Jeu.Strategies;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Scanner;
import java.io.IOException;
import java.io.ObjectInputStream;


import Carte.Carte;
import Jeu.Coup;
import Jeu.Jeu;
import Jeu.Joueur;
import Jeu.Strategie;
import Jeu.TuileBorne;

public class Humaine implements Strategie {
    private transient Scanner scanner = new Scanner(System.in);

    public Coup choisirCoup(ArrayList<Carte> main, LinkedHashSet<TuileBorne> bornes) {
        Joueur joueur = Jeu.getInstance().getJoueurActuel();

        System.out.println("Quelle carte voulez-vous jouer ?");
        for (int i = 1; i <= main.size(); i++) {
            System.out.println(i + " : " + main.get(i - 1));
        }

        int choixCarte = -1;
        while (choixCarte < 1 || choixCarte > main.size()) {
            if (scanner.hasNextInt()) {
                choixCarte = scanner.nextInt();
                scanner.nextLine();
            } else {
                scanner.nextLine();
            }
            if (choixCarte < 1 || choixCarte > main.size()) {
                System.out.println("Choix invalide, veuillez reessayer :");
            }
        }
        Carte carteChoisie = main.get(choixCarte - 1);

        List<TuileBorne> bornesDisponibles = new ArrayList<>();
        for (TuileBorne b : bornes) {
            if (b.getControle() == null && b.getCartes(joueur).size() < 3) {
                bornesDisponibles.add(b);
            }
        }

        System.out.println("Sur quelle borne voulez-vous poser cette carte ?");
        for (int i = 1; i <= bornesDisponibles.size(); i++) {
            System.out.println(i + " : " + bornesDisponibles.get(i - 1));
        }

        int choixBorne = -1;
        while (choixBorne < 1 || choixBorne > bornesDisponibles.size()) {
            if (scanner.hasNextInt()) {
                choixBorne = scanner.nextInt();
                scanner.nextLine();
            } else {
                scanner.nextLine();
            }
            if (choixBorne < 1 || choixBorne > bornesDisponibles.size()) {
                System.out.println("Choix invalide, veuillez reessayer :");
            }
        }
        TuileBorne borneChoisie = bornesDisponibles.get(choixBorne - 1);

        return new Coup(carteChoisie, borneChoisie, joueur);
    }

    private void readObject(ObjectInputStream in) throws IOException, ClassNotFoundException {
        in.defaultReadObject();
        this.scanner = new Scanner(System.in);
    }
}
