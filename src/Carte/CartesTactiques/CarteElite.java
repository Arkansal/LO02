package Carte.CartesTactiques;

import java.util.Scanner;
import Carte.CarteTactique;
import Carte.Couleur;
import Jeu.Jeu;
import Jeu.Strategies.Humaine;

public abstract class CarteElite extends CarteTactique {
    protected int numero;
    protected Couleur couleur;

    public CarteElite(String nom) {
        super(nom);
    }

    public int getNum() {
        return this.numero;
    }

    public Couleur getCouleur() {
        return this.couleur;
    }

    public void setNum(int numero) {
        this.numero = numero;
    }

    public void setCouleur(Couleur couleur) {
        this.couleur = couleur;
    }

    protected Couleur demanderCouleur() {
        Couleur[] couleurs = Couleur.values();
        if (!(Jeu.getInstance().getJoueurActuel().getStrategie() instanceof Humaine)) {
            return couleurs[0];
        }
        Scanner sc = new Scanner(System.in);
        System.out.println("Choisissez une couleur :");
        for (int i = 0; i < couleurs.length; i++) {
            System.out.println((i + 1) + " : " + couleurs[i]);
        }
        int choix = sc.nextInt();
        if (choix < 1 || choix > couleurs.length) {
            choix = 1;
        }
        return couleurs[choix - 1];
    }

    protected int demanderNumero(int min, int max) {
        if (!(Jeu.getInstance().getJoueurActuel().getStrategie() instanceof Humaine)) {
            return max;
        }
        Scanner sc = new Scanner(System.in);
        int choix = min - 1;
        while (choix < min || choix > max) {
            System.out.println("Choisissez une valeur entre " + min + " et " + max + " :");
            choix = sc.nextInt();
        }
        return choix;
    }

    @Override
    public String toString() {
        if (this.couleur != null && this.numero > 0) {
            return this.name + " (" + this.couleur + " " + this.numero + ")";
        }
        return super.toString();
    }
}
