package Jeu;

import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.util.Map;

import Carte.Carte;

public class TuileBorne {
    private int numero;
    private Joueur controle = null;
    private Map<Joueur, List<Carte>> CartesJoueurs = new HashMap<>();

    public TuileBorne(int n) {
        this.numero = n;
    }

    public boolean AjouterCarte(Joueur j, Carte c) {
        CartesJoueurs.putIfAbsent(j, new ArrayList<Carte>());
        List<Carte> cartes = CartesJoueurs.get(j);
        if (cartes.size() < 3) {
            cartes.add(c);
            return true;
        }
        return false;
    }

    public boolean ajouterCarte(Joueur j, Carte c) {
        return AjouterCarte(j, c);
    }

    public boolean estRevendicable(Joueur j) {
        if(this.controle == null && this.CartesJoueurs.get(j).size() == 3) {
            return true;
        }
        else {
            return false;
        }
    }

    public int getNumero() {
        return this.numero;
    }

    public Joueur getControle() {
        return this.controle;
    }

    public List<Carte> getCartes(Joueur j) {
        return CartesJoueurs.getOrDefault(j, new ArrayList<>());
    }

    public Joueur comparerCombinaison() {
        return new Joueur();
    }

    public void revendiquer(Joueur j) {
        if (this.controle == null) {
            this.controle = j;
        } //TODO : Changer le code de la méthode avec les calculs de points (maybe type de retour de type Joueur/Boolean)
    }

    @Override
    public String toString() {
        String controleur = (this.controle == null) ? "aucun" : "Joueur " + this.controle.getId();
        StringBuilder cartes = new StringBuilder();
        for (Map.Entry<Joueur, List<Carte>> entree : this.CartesJoueurs.entrySet()) {
            cartes.append(" J").append(entree.getKey().getId()).append(entree.getValue());
        }
        return "Tuile " + this.numero + " [controle: " + controleur + ",  cartes:" + cartes + "]";
    }
}
