import java.io.ByteArrayInputStream;
import Carte.CarteTactique;
import Jeu.Jeu;
import Jeu.Joueur;

public class TestModeTactique {
    public static void main(String[] args) {
        System.setIn(new ByteArrayInputStream("2\n2\n3\n".getBytes()));
        Jeu jeu = Jeu.getInstance();

        System.out.println("Mode Tactique active : " + jeu.isModeTactique());

        Joueur j1 = jeu.getJoueurActuel();
        j1.piocherClan(7);
        System.out.println("Main 7 cartes : " + (j1.getMain().size() == 7));

        j1.piocherTactique(1);
        boolean aTactique = j1.getMain().get(j1.getMain().size() - 1) instanceof CarteTactique;
        System.out.println("Pioche Tactique OK : " + aTactique);
    }
}
