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
    private boolean colinMaillard = false;
    private int maxCartes = 3;

    public TuileBorne(int n) {
        this.numero = n;
    }

    public boolean ajouterCarte(Joueur j, Carte c) {
        CartesJoueurs.putIfAbsent(j, new ArrayList<Carte>());
        List<Carte> cartes = CartesJoueurs.get(j);
        if (cartes.size() < this.maxCartes) {
            cartes.add(c);
            if (cartes.size() == this.maxCartes && this.premierComplet == null) {
                this.premierComplet = j;
            }
            return true;
        }
        return false;
    }

    public boolean estRevendicable(Joueur j) {
        return this.controle == null && getCartes(j).size() == this.maxCartes;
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
            if (this.premierComplet == j && cartes.size() < this.maxCartes) {
                this.premierComplet = null;
            }
            return true;
        }
        return false;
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
        if (cartes == null || cartes.size() < this.maxCartes) {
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

        if (this.colinMaillard) {
            return 100 + somme;
        }

        Collections.sort(valeurs);
        boolean brelan = valeurs.get(0).equals(valeurs.get(valeurs.size() - 1));
        boolean suite = true;
        for (int i = 1; i < valeurs.size(); i++) {
            if (valeurs.get(i) != valeurs.get(i - 1) + 1) {
                suite = false;
                break;
            }
        }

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
        if (this.controle != null || getCartes(j).size() < this.maxCartes) {
            return false;
        }
        Joueur gagnant = comparerCombinaison();
        if (gagnant == j) {
            this.controle = j;
            return true;
        }
        return false;
    }

    public void activerColinMaillard() {
        this.colinMaillard = true;
    }

    public void activerCombatDeBoue() {
        this.maxCartes = 4;
    }

    public boolean isColinMaillard() {
        return this.colinMaillard;
    }

    public int getMaxCartes() {
        return this.maxCartes;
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
