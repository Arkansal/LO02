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
import Carte.CartesTactiques.CarteElite;

public class TuileBorne implements Serializable {
    private int numero;
    private Joueur controle = null;
    private Joueur premierComplet = null;
    private Map<Joueur, List<Carte>> CartesJoueurs = new HashMap<>();

    public TuileBorne(int n) {
        this.numero = n;
    }

    public boolean AjouterCarte(Joueur j, Carte c) {
        CartesJoueurs.putIfAbsent(j, new ArrayList<Carte>());
        List<Carte> cartes = CartesJoueurs.get(j);
        if (cartes.size() < 3) {
            cartes.add(c);
            if (cartes.size() == 3 && this.premierComplet == null) {
                this.premierComplet = j;
            }
            return true;
        }
        return false;
    }

    public boolean ajouterCarte(Joueur j, Carte c) {
        return AjouterCarte(j, c);
    }

    public boolean estRevendicable(Joueur j) {
        if(this.controle == null && getCartes(j).size() == 3) {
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

    private int evaluerCombinaison(List<Carte> cartes) {
        if (cartes == null || cartes.size() < 3) {
            return 0;
        }
        List<Integer> valeurs = new ArrayList<>();
        boolean memeCouleur = true;
        Couleur premiereCouleur = null;
        int somme = 0;

        for (Carte c : cartes) {
            int val;
            Couleur col;
            if (c instanceof CarteClan) {
                CarteClan clan = (CarteClan) c;
                val = clan.getNum();
                col = clan.getCouleur();
            } else if (c instanceof CarteElite) {
                CarteElite elite = (CarteElite) c;
                if (elite.getCouleur() == null || elite.getNum() <= 0) {
                    return 0;
                }
                val = elite.getNum();
                col = elite.getCouleur();
            } else {
                return 0;
            }

            if (premiereCouleur == null) {
                premiereCouleur = col;
            } else if (col != premiereCouleur) {
                memeCouleur = false;
            }
            valeurs.add(val);
            somme += val;
        }

        Collections.sort(valeurs);
        boolean brelan = valeurs.get(0).equals(valeurs.get(1)) && valeurs.get(1).equals(valeurs.get(2));
        boolean suite = (valeurs.get(1) == valeurs.get(0) + 1) && (valeurs.get(2) == valeurs.get(1) + 1);

        int rang = 1;
        if (suite && memeCouleur) {
            rang = 5;
        } else if (brelan) {
            rang = 4;
        } else if (memeCouleur) {
            rang = 3;
        } else if (suite) {
            rang = 2;
        }

        return rang * 100 + somme;
    }

    public Joueur comparerCombinaison() {
        if (this.CartesJoueurs.size() < 2) {
            return null;
        }
        Joueur gagnant = null;
        int meilleurScore = 0;
        boolean egalite = false;

        for (Map.Entry<Joueur, List<Carte>> entree : this.CartesJoueurs.entrySet()) {
            int score = evaluerCombinaison(entree.getValue());
            if (score == 0) {
                return null;
            }
            if (score > meilleurScore) {
                meilleurScore = score;
                gagnant = entree.getKey();
                egalite = false;
            } else if (score == meilleurScore) {
                egalite = true;
            }
        }

        if (egalite) {
            return this.premierComplet;
        }
        return gagnant;
    }

    public boolean revendiquer(Joueur j) {
        if (this.controle != null || getCartes(j).size() < 3) {
            return false;
        }
        Joueur gagnant = comparerCombinaison();
        if (gagnant == j) {
            this.controle = j;
            return true;
        }
        return false;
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
