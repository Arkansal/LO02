package Pioche;
import java.util.*;
import java.io.Serializable;

import Carte.Carte;

public abstract class Pioche<T extends Carte> implements Serializable {
    protected ArrayList<T> cartes = new ArrayList<>();

    public T piocher() {
        return cartes.isEmpty() ? null : cartes.removeFirst();
    }

    public void melanger() {
        Collections.shuffle(this.cartes);
    }

    public boolean estVide() {
        return cartes.isEmpty();
    }

    public void ajouterSous(T c) {
        if (c != null) {
            this.cartes.add(0, c);
        }
    }

    @Override
    public String toString() {
        return this.getClass().getSimpleName() + " : " + this.cartes.size() + " cartes restantes";
    }
}
