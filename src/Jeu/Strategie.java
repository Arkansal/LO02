package Jeu;

import java.util.*;

import Carte.Carte;

public interface Strategie {
    public Coup choisirCoup(ArrayList<Carte> main, LinkedHashSet<TuileBorne> bornes, Joueur j);   
}
