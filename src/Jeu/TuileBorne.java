package Jeu;

import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.util.Map;
import java.io.Serializable;

import java.util.Collections;
import Carte.CarteClan;

import Carte.Carte;
import Carte.Couleur;
import Carte.CartesTactiques.ColinMaillard;
import Carte.CartesTactiques.CombatDeBoue;

public class TuileBorne implements Serializable {
    private int numero;
    private Joueur controle = null;
    private Map<Joueur, List<Carte>> CartesJoueurs = new HashMap<>();
    private boolean combatDeBoue = false;
    private boolean colinMaillard = false;
    private Joueur premierPlein = null;

    public TuileBorne(int n) {
        this.numero = n;
    }

    public int getNbCartesRequises() {
        if (this.combatDeBoue) {
            return 4;
        } else {
            return 3;
        }
    }

    public int getMaxCartes() {
        return getNbCartesRequises();
    }

    public void setCombatDeBoue(boolean combatDeBoue) {
        this.combatDeBoue = combatDeBoue;
        if (combatDeBoue) {
            this.premierPlein = null;
        }
    }

    public void activerCombatDeBoue() {
        setCombatDeBoue(true);
    }

    public boolean isCombatDeBoue() {
        return this.combatDeBoue;
    }

    public void setColinMaillard(boolean colinMaillard) {
        this.colinMaillard = colinMaillard;
    }

    public void activerColinMaillard() {
        setColinMaillard(true);
    }

    public boolean isColinMaillard() {
        return this.colinMaillard;
    }

    public boolean AjouterCarte(Joueur j, Carte c) {
        if (c instanceof CombatDeBoue) {
            setCombatDeBoue(true);
            return true;
        }
        if (c instanceof ColinMaillard) {
            setColinMaillard(true);
            return true;
        }
        CartesJoueurs.putIfAbsent(j, new ArrayList<Carte>());
        List<Carte> cartes = CartesJoueurs.get(j);
        if (cartes.size() < getNbCartesRequises()) {
            cartes.add(c);
            if (cartes.size() == getNbCartesRequises() && this.premierPlein == null) {
                this.premierPlein = j;
            }
            return true;
        }
        return false;
    }

    public boolean ajouterCarte(Joueur j, Carte c) {
        return AjouterCarte(j, c);
    }

    public boolean estControlee() {
        return this.controle != null;
    }

    public boolean retirerCarte(Joueur j, Carte c) {
        if (this.controle != null || c == null) {
            return false;
        }
        List<Carte> cartes = CartesJoueurs.get(j);
        if (cartes != null && cartes.remove(c)) {
            if (this.premierPlein == j && cartes.size() < getNbCartesRequises()) {
                this.premierPlein = null;
            }
            return true;
        }
        return false;
    }

    public boolean estRevendicable(Joueur j) {
        if (this.controle != null || !estPleine(j)) {
            return false;
        }
        if (this.CartesJoueurs.size() < 2) {
            return false;
        }
        for (Joueur joueur : this.CartesJoueurs.keySet()) {
            if (!estPleine(joueur)) {
                return false;
            }
        }
        return true;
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
        if (this.CartesJoueurs.size() < 2) {
            return null;
        }
        Joueur gagnant = null;
        int meilleurScore = 0;
        boolean egalite = false;

        for (Joueur j : CartesJoueurs.keySet()) {
            List<Carte> cartes = CartesJoueurs.get(j);
            int score = calculerPoints(cartes);
            if (score == 0) {
                return null;
            }
            if (score > meilleurScore) {
                meilleurScore = score;
                gagnant = j;
                egalite = false;
            } else if (score == meilleurScore) {
                egalite = true;
            }
        }

        if (egalite) {
            return this.premierPlein;
        }
        return gagnant;
    }

    public boolean revendiquer(Joueur j) {
        if (this.controle != null || !estPleine(j)) {
            return false;
        }
        Joueur gagnant = comparerCombinaison();
        if (gagnant == j) {
            this.controle = j;
            j.getBornes().add(this);
            return true;
        }
        return false;
    }

    public void revendiquer() {
        if (this.controle != null) {
            return;
        }
        Joueur gagnant = comparerCombinaison();
        if (gagnant != null && calculerPoints(CartesJoueurs.get(gagnant)) > 0) {
            this.controle = gagnant;
            gagnant.getBornes().add(this);
        }
    }

    public int calculerPoints(List<Carte> cartes) {
        if (cartes == null || cartes.size() < getNbCartesRequises()) {
            return 0;
        }
        if (this.colinMaillard) {
            return 100 + calculerSomme(cartes);
        }
        if (isSuiteCouleur(cartes)) {
            return 500 + getSommeSuite(cartes);
        } else if (isBrelan(cartes)) {
            return 400 + (cartes.size() * getValeurBrelan(cartes));
        } else if (isCouleur(cartes)) {
            return 300 + calculerSomme(cartes);
        } else if (isSuite(cartes)) {
            return 200 + getSommeSuite(cartes);
        } else if (isSomme(cartes)) {
            return 100 + calculerSomme(cartes);
        }
        return 0;
    }

    public int calculerSomme(List<Carte> cartes) {
        int somme = 0;
        for (Carte c : cartes) {
            somme += getValeurMaxCarte(c);
        }
        return somme;
    }

    private int getValeurMaxCarte(Carte c) {
        for (int v = 9; v >= 1; v--) {
            if (c.peutAvoirValeur(v)) {
                return v;
            }
        }
        return 0;
    }

    private int getValeurBrelan(List<Carte> cartes) {
        return getValeurMaxCarte(cartes.get(0));
    }

    private Couleur getCouleurCarte(Carte c) {
        for (Couleur col : Couleur.values()) {
            if (c.peutAvoirCouleur(col)) {
                return col;
            }
        }
        return null;
    }

    private int getSommeSuite(List<Carte> cartes) {
        if (cartes == null || cartes.size() < getNbCartesRequises()) {
            return 0;
        }
        int n = cartes.size();
        for (int debut = 9 - n + 1; debut >= 1; debut--) {
            boolean[] utilise = new boolean[n];
            if (peutAssocierSuite(cartes, 0, debut, utilise)) {
                int somme = 0;
                for (int i = 0; i < n; i++) {
                    somme += debut + i;
                }
                return somme;
            }
        }
        return 0;
    }

    private boolean peutAssocierSuite(List<Carte> cartes, int index, int debut, boolean[] utilise) {
        if (index == cartes.size()) {
            return true;
        }
        Carte c = cartes.get(index);
        for (int i = 0; i < cartes.size(); i++) {
            int val = debut + i;
            if (!utilise[i] && c.peutAvoirValeur(val)) {
                utilise[i] = true;
                if (peutAssocierSuite(cartes, index + 1, debut, utilise)) {
                    return true;
                }
                utilise[i] = false;
            }
        }
        return false;
    }

    public boolean isSuiteCouleur(List<Carte> cartes) {
        if (isSuite(cartes) && isCouleur(cartes)) {
            return true;
        } else {
            return false;
        }
    }

    public boolean isBrelan(List<Carte> cartes) {
        if (cartes == null || cartes.size() < getNbCartesRequises()) {
            return false;
        }

        int valeur = getValeurMaxCarte(cartes.get(0));
        if (valeur == 0) {
            return false;
        }

        boolean isBrelan = true;
        for (Carte c : cartes) {
            if (!c.peutAvoirValeur(valeur)) {
                isBrelan = false;
                break;
            }
        }

        return isBrelan;
    }

    public boolean isCouleur(List<Carte> cartes) {
        if (cartes == null || cartes.size() < getNbCartesRequises()) {
            return false;
        }

        Couleur couleur = getCouleurCarte(cartes.get(0));
        if (couleur == null) {
            return false;
        }

        boolean isCouleur = true;
        for (Carte c : cartes) {
            if (!c.peutAvoirCouleur(couleur)) {
                isCouleur = false;
                break;
            }
        }

        return isCouleur;
    }

    public boolean isSuite(List<Carte> cartes) {
        if (getSommeSuite(cartes) > 0) {
            return true;
        } else {
            return false;
        }
    }

    public boolean isSomme(List<Carte> cartes) {
        if (cartes == null || cartes.size() < getNbCartesRequises()) {
            return false;
        }
        for (Carte c : cartes) {
            if (getValeurMaxCarte(c) == 0) {
                return false;
            }
        }
        return true;
    }

    public boolean estPleine(Joueur j) {
        if (this.CartesJoueurs.get(j) != null && this.CartesJoueurs.get(j).size() >= getNbCartesRequises()) {
            return true;
        } else {
            return false;
        }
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
