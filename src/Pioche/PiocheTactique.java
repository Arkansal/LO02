package Pioche;

import java.util.List;
import Carte.CarteTactique;
import Carte.CartesTactiques.Banshee;
import Carte.CartesTactiques.ChasseurDeTetes;
import Carte.CartesTactiques.ColinMaillard;
import Carte.CartesTactiques.CombatDeBoue;
import Carte.CartesTactiques.Espion;
import Carte.CartesTactiques.Joker;
import Carte.CartesTactiques.PorteBouclier;
import Carte.CartesTactiques.Stratege;
import Carte.CartesTactiques.Traitre;

public class PiocheTactique extends Pioche<CarteTactique> {
    private static PiocheTactique uniqueInstance;

    private PiocheTactique() {
        List<CarteTactique> toutesLesCartes = List.of(
            new Joker(),
            new Joker(),
            new Espion(),
            new PorteBouclier(),
            new ColinMaillard(),
            new CombatDeBoue(),
            new ChasseurDeTetes(),
            new Stratege(),
            new Banshee(),
            new Traitre()
        );

        this.cartes.addAll(toutesLesCartes);
        this.melanger();
    }

    public static PiocheTactique getInstance() {
        if (uniqueInstance == null) {
            uniqueInstance = new PiocheTactique();
        }
        return uniqueInstance;
    }
}
