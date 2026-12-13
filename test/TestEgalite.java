import java.io.ByteArrayInputStream;
import Carte.CarteClan;
import Carte.Couleur;
import Jeu.Jeu;
import Jeu.Joueur;
import Jeu.TuileBorne;

public class TestEgalite {
    public static void main(String[] args) {
        System.setIn(new ByteArrayInputStream("1\n2\n3\n".getBytes()));
        Jeu jeu = Jeu.getInstance();
        Joueur j1 = jeu.getJoueurActuel();
        Joueur j2 = jeu.getJoueurSuivant(j1);

        TuileBorne t1 = new TuileBorne(1);
        t1.AjouterCarte(j1, new CarteClan(5, Couleur.ROUGE));
        t1.AjouterCarte(j1, new CarteClan(5, Couleur.VERT));
        t1.AjouterCarte(j1, new CarteClan(5, Couleur.BLEU));
        t1.AjouterCarte(j2, new CarteClan(5, Couleur.JAUNE));
        t1.AjouterCarte(j2, new CarteClan(5, Couleur.MARRON));
        t1.AjouterCarte(j2, new CarteClan(5, Couleur.ROUGE));
        System.out.println("Test 1 (Egalite, J1 complet en premier) : " + (t1.comparerCombinaison() == j1));

        TuileBorne t2 = new TuileBorne(2);
        t2.AjouterCarte(j1, new CarteClan(4, Couleur.ROUGE));
        t2.AjouterCarte(j2, new CarteClan(4, Couleur.JAUNE));
        t2.AjouterCarte(j2, new CarteClan(4, Couleur.MARRON));
        t2.AjouterCarte(j2, new CarteClan(4, Couleur.BLEU));
        t2.AjouterCarte(j1, new CarteClan(4, Couleur.VERT));
        t2.AjouterCarte(j1, new CarteClan(4, Couleur.BLEU));
        System.out.println("Test 2 (Egalite, J2 complet en premier) : " + (t2.comparerCombinaison() == j2));
    }
}
