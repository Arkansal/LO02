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
import Jeu.Strategies.Offensive;

public class TestStrategies {
    public static void main(String[] args) {
        System.setIn(new ByteArrayInputStream("1\n2\n3\n".getBytes()));
        Jeu jeu = Jeu.getInstance();
        Joueur joueur = jeu.getJoueurActuel();
        Joueur adversaire = jeu.getJoueurSuivant(joueur);

        // Preparation de la main de test
        ArrayList<Carte> main = new ArrayList<>();
        main.add(new CarteClan(2, Couleur.values()[0]));
        main.add(new CarteClan(8, Couleur.values()[1]));

        // Test Offensive : doit choisir la borne ou le joueur a deja le plus de cartes et jouer la carte la plus forte
        TuileBorne b1 = new TuileBorne(1);
        TuileBorne b2 = new TuileBorne(2);
        b2.AjouterCarte(joueur, new CarteClan(4, Couleur.values()[0]));
        LinkedHashSet<TuileBorne> bornesOff = new LinkedHashSet<>();
        bornesOff.add(b1);
        bornesOff.add(b2);

        Coup coupOff = new Offensive().choisirCoup(main, bornesOff, joueur);
        System.out.println("Test Offensive (borne 2, carte 8) : " + coupOff);

        // Test Defensive avec menace : doit contrer la borne ou l'adversaire a le plus de cartes avec la carte la plus forte
        TuileBorne b3 = new TuileBorne(3);
        b3.AjouterCarte(adversaire, new CarteClan(5, Couleur.values()[0]));
        b3.AjouterCarte(adversaire, new CarteClan(6, Couleur.values()[0]));
        LinkedHashSet<TuileBorne> bornesDef = new LinkedHashSet<>();
        bornesDef.add(b1);
        bornesDef.add(b3);

        Coup coupDef = new Defensive().choisirCoup(main, bornesDef, joueur);
        System.out.println("Test Defensive menace (borne 3, carte 8) : " + coupDef);
    }
}
