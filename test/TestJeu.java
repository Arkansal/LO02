import java.io.ByteArrayInputStream;
import Carte.CarteClan;
import Carte.Couleur;
import Jeu.Jeu;
import Jeu.Joueur;
import Jeu.TuileBorne;
import java.util.ArrayList;

public class TestJeu {
    private static void donnerBorne(TuileBorne b, Joueur gagnant, Joueur perdant) {
        b.AjouterCarte(gagnant, new CarteClan(9, Couleur.ROUGE));
        b.AjouterCarte(gagnant, new CarteClan(9, Couleur.BLEU));
        b.AjouterCarte(gagnant, new CarteClan(9, Couleur.VERT));
        b.AjouterCarte(perdant, new CarteClan(1, Couleur.ROUGE));
        b.AjouterCarte(perdant, new CarteClan(2, Couleur.BLEU));
        b.AjouterCarte(perdant, new CarteClan(4, Couleur.VERT));
        b.revendiquer(gagnant);
    }

    public static void main(String[] args) {
        System.setIn(new ByteArrayInputStream("1\n2\n3\n".getBytes()));
        Jeu jeu = Jeu.getInstance();
        Joueur j1 = jeu.getJoueurActuel();
        Joueur j2 = jeu.getJoueurSuivant(j1);
        ArrayList<TuileBorne> bornes = new ArrayList<>(jeu.getBornes());

        System.out.println("Test 1 (0 borne) : " + (!jeu.verifierVictoire(j1)));

        donnerBorne(bornes.get(0), j1, j2);
        donnerBorne(bornes.get(2), j1, j2);
        donnerBorne(bornes.get(4), j1, j2);
        System.out.println("Test 2 (3 bornes non adjacentes) : " + (!jeu.verifierVictoire(j1)));

        donnerBorne(bornes.get(6), j1, j2);
        donnerBorne(bornes.get(8), j1, j2);
        System.out.println("Test 3 (5 bornes non adjacentes) : " + jeu.verifierVictoire(j1));
    }
}
