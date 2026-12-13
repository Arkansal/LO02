package Carte.CartesTactiques;

import Carte.CarteTactique;
import Jeu.TuileBorne;

public class CombatDeBoue extends CarteTactique {
    private TuileBorne borne;

    public CombatDeBoue() {
        super("Combat de boue");
    }

    public void setBorne(TuileBorne borne) {
        this.borne = borne;
    }

    @Override
    public void appliquerEffet() {
        if (this.borne != null) {
            this.borne.activerCombatDeBoue();
        }
    }
}
