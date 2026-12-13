import java.io.ByteArrayInputStream;
import Carte.CarteClan;
import Carte.Couleur;
import Jeu.Joueur;
import Jeu.TuileBorne;

public class TestRevendiquer {
    public static void main(String[] args) {
        System.setIn(new ByteArrayInputStream("1\n2\n3\n".getBytes()));
        Couleur c1 = Couleur.values()[0];
        Couleur c2 = Couleur.values()[1];
        Joueur j1 = new Joueur();
        Joueur j2 = new Joueur();

        TuileBorne t1 = new TuileBorne(1);
        t1.ajouterCarte(j1, new CarteClan(4, c1));
        t1.ajouterCarte(j1, new CarteClan(5, c1));
        t1.ajouterCarte(j1, new CarteClan(6, c1));
        t1.ajouterCarte(j2, new CarteClan(9, c1));
        t1.ajouterCarte(j2, new CarteClan(9, c2));
        t1.ajouterCarte(j2, new CarteClan(9, c1));

        System.out.println("Test 1 (Perdant revendique) : " + (!t1.revendiquer(j2) && t1.getControle() == null));
        System.out.println("Test 2 (Gagnant revendique) : " + (t1.revendiquer(j1) && t1.getControle() == j1));
        System.out.println("Test 3 (Deja controlee) : " + (!t1.revendiquer(j1) && !t1.revendiquer(j2)));

        TuileBorne t2 = new TuileBorne(2);
        t2.ajouterCarte(j1, new CarteClan(7, c1));
        t2.ajouterCarte(j1, new CarteClan(8, c1));
        System.out.println("Test 4 (Moins de 3 cartes) : " + (!t2.revendiquer(j1) && t2.getControle() == null));
    }
}
