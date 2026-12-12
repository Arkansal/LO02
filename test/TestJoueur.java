import Jeu.Jeu;
import Jeu.Joueur;

public class TestJoueur {
    public static void main(String[] args) {
        Jeu jeu = Jeu.getInstance();
        Joueur j1 = jeu.getJoueurActuel();

        j1.piocherClan(6);
        int avant = j1.getMain().size();
        j1.jouerTour();
        int apres = j1.getMain().size();

        System.out.println("Test main 6 avant : " + (avant == 6));
        System.out.println("Test main 6 apres tour : " + (apres == 6));
    }
}
