import java.io.ByteArrayInputStream;
import Carte.CarteClan;
import Carte.Couleur;
import Jeu.Joueur;
import Jeu.TuileBorne;

public class TestTuileBorne {
    public static void main(String[] args) {
        System.setIn(new ByteArrayInputStream("1\n2\n3\n".getBytes()));
        Joueur j1 = new Joueur();
        Joueur j2 = new Joueur();

        // Test 1 : Suite-couleur (J1) vs Brelan (J2) -> J1 doit gagner
        TuileBorne t1 = new TuileBorne(1);
        t1.AjouterCarte(j1, new CarteClan(1, Couleur.values()[0]));
        t1.AjouterCarte(j1, new CarteClan(2, Couleur.values()[0]));
        t1.AjouterCarte(j1, new CarteClan(3, Couleur.values()[0]));

        t1.AjouterCarte(j2, new CarteClan(9, Couleur.values()[0]));
        t1.AjouterCarte(j2, new CarteClan(9, Couleur.values()[1]));
        t1.AjouterCarte(j2, new CarteClan(9, Couleur.values()[2]));
        System.out.println("Test 1 (Suite-couleur vs Brelan) : " + (t1.comparerCombinaison() == j1));

        // Test 2 : Revendication par le gagnant -> controle doit passer a j1
        t1.revendiquer(j1);
        System.out.println("Test 2 (Revendication gagnant) : " + (t1.getControle() == j1));

        // Test 3 : Borne incomplete (moins de 3 cartes) -> comparerCombinaison doit renvoyer null
        TuileBorne t2 = new TuileBorne(2);
        t2.AjouterCarte(j1, new CarteClan(5, Couleur.values()[0]));
        System.out.println("Test 3 (Borne incomplete) : " + (t2.comparerCombinaison() == null));
    }
}
