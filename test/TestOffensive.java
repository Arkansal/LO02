import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import Carte.Carte;
import Carte.CarteClan;
import Carte.Couleur;
import Jeu.Coup;
import Jeu.Jeu;
import Jeu.Joueur;
import Jeu.TuileBorne;
import Jeu.Strategies.Offensive;

public class TestOffensive {
    public static void main(String[] args) {
        System.setIn(new ByteArrayInputStream("1\n2\n3\n".getBytes()));
        Jeu jeu = Jeu.getInstance();
        Joueur joueur = jeu.getJoueurActuel();
        Offensive strategie = new Offensive();

        ArrayList<Carte> main = new ArrayList<>();
        main.add(new CarteClan(2, Couleur.values()[0]));
        main.add(new CarteClan(8, Couleur.values()[1]));

        TuileBorne borne1 = new TuileBorne(1);
        TuileBorne borne2 = new TuileBorne(2);
        borne2.AjouterCarte(joueur, new CarteClan(4, Couleur.values()[0]));

        LinkedHashSet<TuileBorne> bornes = new LinkedHashSet<>();
        bornes.add(borne1);
        bornes.add(borne2);

        Coup coup = strategie.choisirCoup(main, bornes, joueur);
        coup.getBorne().AjouterCarte(coup.getJoueur(), coup.getCarte());

        System.out.println("Resultat : " + coup);
        System.out.println("Tuile finale : " + coup.getBorne());
    }
}
