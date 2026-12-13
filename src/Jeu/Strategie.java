package Jeu;

import java.util.*;
import java.io.Serializable;

import Carte.Carte;

public interface Strategie extends Serializable {
    public Coup choisirCoup(ArrayList<Carte> main, LinkedHashSet<TuileBorne> bornes, Joueur j);
}
