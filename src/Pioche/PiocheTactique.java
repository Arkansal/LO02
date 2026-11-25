package Pioche;

import Carte.CarteTactique;

public class PiocheTactique extends Pioche<CarteTactique> {
    private static PiocheTactique uniqueInstance;

    private PiocheTactique() {
        //TODO : Ajouter les cartes tactiques quand elles seront créées
    }

    public static PiocheTactique getInstance() {
        if (uniqueInstance == null) {
            uniqueInstance = new PiocheTactique();
        }
        return uniqueInstance;
    }
}
