package Carte.CartesTactiques;

import Carte.CarteTactique;
import Jeu.TuileBorne;

public class ColinMaillard extends CarteTactique {
    private TuileBorne borne;

    public ColinMaillard() {
        super("Colin Maillard");
    }

    public void setBorne(TuileBorne borne) {
        this.borne = borne;
    }

    @Override
    public void appliquerEffet() {
        if (this.borne != null) {
            this.borne.activerColinMaillard();
        }
    }
}
