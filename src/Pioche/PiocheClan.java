package Pioche;
import Carte.*;

public class PiocheClan extends Pioche<CarteClan> {
    private static PiocheClan uniqueInstance;

    private PiocheClan() {
        for(Couleur c : Couleur.values()) {
            for(int i = 1; i <= 9; i++) {
                this.AjouterCarte(new CarteClan(i, c));
            }
        }
        this.melanger();
    }

    public static PiocheClan getInstance() {
        if (uniqueInstance == null) {
            uniqueInstance = new PiocheClan();
        }
        return uniqueInstance;
    }

}
