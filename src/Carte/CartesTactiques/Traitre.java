package Carte.CartesTactiques;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import Carte.Carte;
import Carte.CarteClan;
import Carte.CarteTactique;
import Jeu.Jeu;
import Jeu.Joueur;
import Jeu.TuileBorne;
import Jeu.Strategies.Humaine;

public class Traitre extends CarteTactique {

    public Traitre() {
        super("Traitre");
    }

    public void appliquerEffet() {
    }

    public void appliquerEffet(Joueur joueur, TuileBorne borneDestinationPreferee) {
        Jeu jeu = Jeu.getInstance();
        Joueur adversaire = jeu.getJoueurSuivant(joueur);

        List<TuileBorne> sources = new ArrayList<>();
        for (TuileBorne b : jeu.getBornes()) {
            if (!b.estControlee()) {
                for (Carte c : b.getCartes(adversaire)) {
                    if (c instanceof CarteClan) {
                        sources.add(b);
                        break;
                    }
                }
            }
        }
        if (sources.isEmpty()) {
            return;
        }

        TuileBorne borneSource;
        if (joueur.getStrategie() instanceof Humaine) {
            Scanner sc = jeu.getScanner();
            System.out.println("Choisissez la borne ou voler une carte Clan adverse :");
            for (int i = 0; i < sources.size(); i++) {
                System.out.println((i + 1) + " : " + sources.get(i));
            }
            int idx = (sc.hasNextInt() ? sc.nextInt() : 1) - 1;
            if (sc.hasNextLine()) sc.nextLine();
            borneSource = (idx >= 0 && idx < sources.size()) ? sources.get(idx) : sources.get(0);
        } else {
            borneSource = sources.get(0);
        }

        List<Carte> cartesVolables = new ArrayList<>();
        for (Carte c : borneSource.getCartes(adversaire)) {
            if (c instanceof CarteClan) {
                cartesVolables.add(c);
            }
        }
        if (cartesVolables.isEmpty()) {
            return;
        }

        Carte carteChoisie;
        if (joueur.getStrategie() instanceof Humaine) {
            Scanner sc = jeu.getScanner();
            System.out.println("Choisissez la carte Clan adverse a voler :");
            for (int i = 0; i < cartesVolables.size(); i++) {
                System.out.println((i + 1) + " : " + cartesVolables.get(i));
            }
            int idx = (sc.hasNextInt() ? sc.nextInt() : 1) - 1;
            if (sc.hasNextLine()) sc.nextLine();
            carteChoisie = (idx >= 0 && idx < cartesVolables.size()) ? cartesVolables.get(idx) : cartesVolables.get(0);
        } else {
            carteChoisie = cartesVolables.get(0);
        }

        TuileBorne borneDest = null;
        if (borneDestinationPreferee != null && !borneDestinationPreferee.estControlee()
                && borneDestinationPreferee.getCartes(joueur).size() < borneDestinationPreferee.getMaxCartes()) {
            borneDest = borneDestinationPreferee;
        } else {
            List<TuileBorne> dests = new ArrayList<>();
            for (TuileBorne b : jeu.getBornes()) {
                if (!b.estControlee() && b.getCartes(joueur).size() < b.getMaxCartes()) {
                    dests.add(b);
                }
            }
            if (dests.isEmpty()) {
                return;
            }
            borneDest = dests.get(0);
        }

        appliquerEffet(joueur, adversaire, borneSource, carteChoisie, borneDest);
    }

    public boolean appliquerEffet(Joueur joueur, Joueur adversaire, TuileBorne borneSource, Carte carte, TuileBorne borneDestination) {
        if (joueur == null || adversaire == null || borneSource == null || borneDestination == null || carte == null) {
            return false;
        }
        if (!(carte instanceof CarteClan)) {
            return false;
        }
        if (borneSource.estControlee() || borneDestination.estControlee()) {
            return false;
        }
        if (borneDestination.getCartes(joueur).size() >= borneDestination.getMaxCartes()) {
            return false;
        }
        if (borneSource.retirerCarte(adversaire, carte)) {
            return borneDestination.ajouterCarte(joueur, carte);
        }
        return false;
    }
}
