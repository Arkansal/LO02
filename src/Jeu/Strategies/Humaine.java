package Jeu.Strategies;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Scanner;

import Carte.Carte;
import Jeu.Coup;
import Jeu.Strategie;
import Jeu.TuileBorne;

public class Humaine implements Strategie {

    public Coup choisirCoup(ArrayList<Carte> main, LinkedHashSet<TuileBorne> bornes) {
        System.out.println("Humaine");
        System.out.println("Quelle carte voulez-vous Jouer ?");
        for(int i = 1; i <= main.size(); i++) {
            System.out.println(i + " : " + main.get(i-1).toString());
        }
        return new Coup();
    }
    
}
