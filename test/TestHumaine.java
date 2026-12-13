import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import Carte.Carte;
import Carte.CarteClan;
import Carte.Couleur;
import Jeu.Coup;
import Jeu.Jeu;
import Jeu.TuileBorne;
import Jeu.Strategies.Humaine;

public class TestHumaine {
    public static void main(String[] args) {
        System.setIn(new ByteArrayInputStream("1\n1\n1\n1\n1\n".getBytes()));
        Jeu jeu = Jeu.getInstance();
        Humaine strategie = new Humaine();

        ArrayList<Carte> main = new ArrayList<>();
        main.add(new CarteClan(3, Couleur.values()[0]));
        main.add(new CarteClan(7, Couleur.values()[1]));

        LinkedHashSet<TuileBorne> bornes = new LinkedHashSet<>();
        bornes.add(new TuileBorne(1));
        bornes.add(new TuileBorne(2));

        Coup coup = strategie.choisirCoup(main, bornes, jeu.getJoueurActuel());
        coup.getBorne().AjouterCarte(coup.getJoueur(), coup.getCarte());
        System.out.println("Resultat : " + coup);
        System.out.println("Tuile finale : " + coup.getBorne());
    }
}
