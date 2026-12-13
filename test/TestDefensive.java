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
import Jeu.Strategies.Defensive;

public class TestDefensive {
    public static void main(String[] args) {
        System.setIn(new ByteArrayInputStream("1\n2\n3\n".getBytes()));
        Jeu jeu = Jeu.getInstance();
        Joueur joueur = jeu.getJoueurActuel();
        Joueur adversaire = jeu.getJoueurSuivant(joueur);
        Defensive strategie = new Defensive();

        ArrayList<Carte> main = new ArrayList<>();
        main.add(new CarteClan(2, Couleur.values()[0]));
        main.add(new CarteClan(8, Couleur.values()[1]));

        TuileBorne borne1 = new TuileBorne(1);
        TuileBorne borne2 = new TuileBorne(2);
        borne2.AjouterCarte(adversaire, new CarteClan(5, Couleur.values()[0]));
        borne2.AjouterCarte(adversaire, new CarteClan(6, Couleur.values()[0]));

        LinkedHashSet<TuileBorne> bornes = new LinkedHashSet<>();
        bornes.add(borne1);
        bornes.add(borne2);

        Coup coupMenace = strategie.choisirCoup(main, bornes, joueur);
        coupMenace.getBorne().AjouterCarte(coupMenace.getJoueur(), coupMenace.getCarte());
        System.out.println("Test 1 (Menace) : " + coupMenace);
        System.out.println("Tuile finale : " + coupMenace.getBorne());

        LinkedHashSet<TuileBorne> bornesVides = new LinkedHashSet<>();
        bornesVides.add(new TuileBorne(3));
        Coup coupCalme = strategie.choisirCoup(main, bornesVides, joueur);
        System.out.println("Test 2 (Sans menace) : " + coupCalme);
    }
}
