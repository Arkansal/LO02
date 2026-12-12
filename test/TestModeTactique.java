import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import Carte.Carte;
import Carte.CarteClan;
import Carte.CarteTactique;
import Carte.Couleur;
import Carte.CartesTactiques.Espion;
import Carte.CartesTactiques.Joker;
import Carte.CartesTactiques.PorteBouclier;
import Jeu.Coup;
import Jeu.Jeu;
import Jeu.Joueur;
import Jeu.Strategie;
import Jeu.TuileBorne;

public class TestModeTactique {
    public static void main(String[] args) {
        System.setIn(new ByteArrayInputStream("2\n2\n3\n".getBytes()));
        Jeu jeu = Jeu.getInstance();

        testerInitialisationTactique(jeu);
        testerLimiteTactique(jeu);
        testerBlocageJouerTour(jeu);
        testerCartesElite();
        testerEvaluationCarteElite(jeu);
    }

    private static void testerInitialisationTactique(Jeu jeu) {
        System.out.println("Mode Tactique active : " + jeu.isModeTactique());

        Joueur j1 = jeu.getJoueurActuel();
        j1.piocherClan(7);
        System.out.println("Main 7 cartes : " + (j1.getMain().size() == 7));

        j1.piocherTactique(1);
        Carte derniere = j1.getMain().get(j1.getMain().size() - 1);
        System.out.println("Pioche Tactique OK : " + (derniere instanceof CarteTactique));
    }

    private static void testerLimiteTactique(Jeu jeu) {
        Joueur j1 = jeu.getJoueurActuel();
        Joueur j2 = jeu.getJoueurSuivant(j1);
        TuileBorne borne = jeu.getBornes().iterator().next();

        System.out.println("J1 peut jouer Tactique (0 vs 0) : " + j1.peutJouerTactique());

        j1.piocherTactique(1);
        Carte tactiqueJ1 = j1.getMain().get(j1.getMain().size() - 1);
        j1.poseCarte(new Coup(tactiqueJ1, borne, j1));
        System.out.println("J1 bloque apres 1 Tactique (1 vs 0) : " + !j1.peutJouerTactique());
        System.out.println("J2 peut jouer Tactique (0 vs 1) : " + j2.peutJouerTactique());

        j2.piocherTactique(1);
        Carte tactiqueJ2 = j2.getMain().get(j2.getMain().size() - 1);
        j2.poseCarte(new Coup(tactiqueJ2, borne, j2));
        System.out.println("J1 debloque apres Tactique de J2 (1 vs 1) : " + j1.peutJouerTactique());
    }

    private static void testerBlocageJouerTour(Jeu jeu) {
        Joueur j1 = jeu.getJoueurActuel();
        TuileBorne borne = jeu.getBornes().iterator().next();

        j1.piocherTactique(1);
        Carte tactiqueAvance = j1.getMain().get(j1.getMain().size() - 1);
        j1.poseCarte(new Coup(tactiqueAvance, borne, j1));

        j1.piocherTactique(1);
        Carte tactiqueRefusee = j1.getMain().get(j1.getMain().size() - 1);
        Carte clanValide = new CarteClan(5, Couleur.BLEU);
        j1.getMain().add(clanValide);

        j1.setStrategie(new Strategie() {
            private int appel = 0;

            @Override
            public Coup choisirCoup(ArrayList<Carte> main, LinkedHashSet<TuileBorne> bornes) {
                appel++;
                if (appel == 1) {
                    return new Coup(tactiqueRefusee, borne, j1);
                }
                return new Coup(clanValide, borne, j1);
            }
        });

        j1.jouerTour();
        System.out.println("Tactique refusee dans jouerTour : " + j1.getMain().contains(tactiqueRefusee));
        System.out.println("Clan acceptee dans jouerTour : " + !j1.getMain().contains(clanValide));
    }

    private static void testerCartesElite() {
        Couleur attendue = Couleur.values()[0];

        Joker joker = new Joker();
        joker.appliquerEffet();
        System.out.println("Joker effet OK : " + (joker.getNum() == 9 && joker.getCouleur() == attendue));

        Espion espion = new Espion();
        espion.appliquerEffet();
        System.out.println("Espion effet OK : " + (espion.getNum() == 7 && espion.getCouleur() == attendue));

        PorteBouclier pb = new PorteBouclier();
        pb.appliquerEffet();
        System.out.println("PorteBouclier effet OK : " + (pb.getNum() == 3 && pb.getCouleur() == attendue));
    }
    private static void testerEvaluationCarteElite(Jeu jeu) {
        Joueur j1 = jeu.getJoueurActuel();
        Joueur j2 = jeu.getJoueurSuivant(j1);
        TuileBorne borne = new TuileBorne(99);

        Joker joker = new Joker();
        joker.setCouleur(Couleur.ROUGE);
        joker.setNum(9);

        borne.AjouterCarte(j1, new CarteClan(7, Couleur.ROUGE));
        borne.AjouterCarte(j1, new CarteClan(8, Couleur.ROUGE));
        borne.AjouterCarte(j1, joker);

        borne.AjouterCarte(j2, new CarteClan(9, Couleur.BLEU));
        borne.AjouterCarte(j2, new CarteClan(9, Couleur.VERT));
        borne.AjouterCarte(j2, new CarteClan(9, Couleur.JAUNE));

        System.out.println("Suite-Couleur avec Joker bat Brelan : " + (borne.comparerCombinaison() == j1));
    }
}
