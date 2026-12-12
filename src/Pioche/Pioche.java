package Pioche;
import java.util.*;

import Carte.Carte;

public abstract class Pioche<T extends Carte> {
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

    @Override
    public String toString() {
        return this.getClass().getSimpleName() + " : " + this.cartes.size() + " cartes restantes";
    }
}
