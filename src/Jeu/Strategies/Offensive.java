package Jeu.Strategies;

import java.util.ArrayList;
import java.util.LinkedHashSet;

import Carte.Carte;
import Jeu.Coup;
import Jeu.Strategie;
import Jeu.TuileBorne;

public class Offensive implements Strategie{

    public Coup choisirCoup(ArrayList<Carte> main, LinkedHashSet<TuileBorne> bornes) {
        System.out.println("Offensif");
        return new Coup();
    }

}
