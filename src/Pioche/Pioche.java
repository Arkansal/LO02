package Pioche;
import java.util.*;

import Carte.Carte;

public abstract class Pioche<T extends Carte> {
    protected ArrayList<T> cartes = new ArrayList<>();

    public void AjouterCarte(T c) {
        this.cartes.add(c);
    }

    public T piocher() {
        return cartes.isEmpty() ? null : cartes.removeFirst();
    }

    public void melanger() {
        Collections.shuffle(this.cartes);
    }

    public boolean estVide() {
        return cartes.isEmpty();
    }
}
