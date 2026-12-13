import java.io.ByteArrayInputStream;
import Carte.*;
import Jeu.*;
import Pioche.*;

public class TestToString {
    public static void main(String[] args) {
        System.setIn(new ByteArrayInputStream("1\n2\n3\n".getBytes()));
        Carte carte = new CarteClan(5, Couleur.values()[0]);
        System.out.println(carte);
        System.out.println(new CarteTactique("Test") {
            public void appliquerEffet() {}
        });
        Joueur j = new Joueur();
        TuileBorne t = new TuileBorne(1);
        System.out.println(j);
        System.out.println(t);
        System.out.println(new Coup(carte, t, j));
        System.out.println(PiocheClan.getInstance());
        System.out.println(PiocheTactique.getInstance());
    }
}
