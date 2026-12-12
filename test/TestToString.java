import Carte.*;
import Jeu.*;
import Jeu.Strategies.Humaine;
import Pioche.*;

public class TestToString {
    public static void main(String[] args) {
        System.out.println(new CarteClan(5, Couleur.values()[0]));
        System.out.println(new CarteTactique("Test") {
            public void appliquerEffet() {}
        });
        System.out.println(new Joueur());
        System.out.println(new TuileBorne(1));
        System.out.println(new Coup());
        System.out.println(PiocheClan.getInstance());
        System.out.println(PiocheTactique.getInstance());
    }
}
