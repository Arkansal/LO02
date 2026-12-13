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
import Carte.CartesTactiques.ColinMaillard;
import Carte.CartesTactiques.CombatDeBoue;
import Carte.CartesTactiques.ChasseurDeTetes;
import Carte.CartesTactiques.Stratege;
import Carte.CartesTactiques.Banshee;
import Carte.CartesTactiques.Traitre;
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
        testerModeCombat(jeu);
        testerChasseurDeTetes(jeu);
        testerStratege(jeu);
        testerBanshee(jeu);
        testerTraitre(jeu);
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
            public Coup choisirCoup(ArrayList<Carte> main, LinkedHashSet<TuileBorne> bornes, Joueur j) {
                appel++;
                if (appel == 1) {
                    return new Coup(tactiqueRefusee, borne, j);
                }
                return new Coup(clanValide, borne, j);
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

        borne.ajouterCarte(j1, new CarteClan(7, Couleur.ROUGE));
        borne.ajouterCarte(j1, new CarteClan(8, Couleur.ROUGE));
        borne.ajouterCarte(j1, joker);

        borne.ajouterCarte(j2, new CarteClan(9, Couleur.BLEU));
        borne.ajouterCarte(j2, new CarteClan(9, Couleur.VERT));
        borne.ajouterCarte(j2, new CarteClan(9, Couleur.JAUNE));

        System.out.println("Suite-Couleur avec Joker bat Brelan : " + (borne.comparerCombinaison() == j1));
    }

    private static void testerModeCombat(Jeu jeu) {
        Joueur j1 = jeu.getJoueurActuel();
        Joueur j2 = jeu.getJoueurSuivant(j1);

        TuileBorne borneCM = new TuileBorne(97);
        j1.poseCarte(new Coup(new ColinMaillard(), borneCM, j1));
        borneCM.ajouterCarte(j1, new CarteClan(9, Couleur.ROUGE));
        borneCM.ajouterCarte(j1, new CarteClan(8, Couleur.BLEU));
        borneCM.ajouterCarte(j1, new CarteClan(7, Couleur.VERT));
        borneCM.ajouterCarte(j2, new CarteClan(1, Couleur.JAUNE));
        borneCM.ajouterCarte(j2, new CarteClan(2, Couleur.JAUNE));
        borneCM.ajouterCarte(j2, new CarteClan(3, Couleur.JAUNE));
        System.out.println("ColinMaillard (somme 24 bat suite-couleur 6) : " + (borneCM.comparerCombinaison() == j1));

        TuileBorne borneBoue = new TuileBorne(98);
        j1.poseCarte(new Coup(new CombatDeBoue(), borneBoue, j1));
        borneBoue.ajouterCarte(j1, new CarteClan(1, Couleur.ROUGE));
        borneBoue.ajouterCarte(j1, new CarteClan(2, Couleur.ROUGE));
        borneBoue.ajouterCarte(j1, new CarteClan(3, Couleur.ROUGE));
        borneBoue.ajouterCarte(j2, new CarteClan(1, Couleur.BLEU));
        borneBoue.ajouterCarte(j2, new CarteClan(2, Couleur.BLEU));
        borneBoue.ajouterCarte(j2, new CarteClan(3, Couleur.BLEU));
        System.out.println("CombatDeBoue non revendicable a 3 cartes : " + !borneBoue.estRevendicable(j1));
        borneBoue.ajouterCarte(j1, new CarteClan(4, Couleur.ROUGE));
        borneBoue.ajouterCarte(j2, new CarteClan(5, Couleur.JAUNE));
        System.out.println("CombatDeBoue revendicable a 4 cartes : " + borneBoue.estRevendicable(j1));
    }
    private static void testerChasseurDeTetes(Jeu jeu) {
        Joueur j1 = jeu.getJoueurActuel();
        TuileBorne borne = jeu.getBornes().iterator().next();

        ChasseurDeTetes cdt = new ChasseurDeTetes();
        j1.getMain().add(cdt);
        int tailleAvant = j1.getMain().size();
        j1.poseCarte(new Coup(cdt, borne, j1));

        System.out.println("ChasseurDeTetes main OK : " + (j1.getMain().size() == tailleAvant));
        System.out.println("Avant : " + tailleAvant + " | Apres : " + j1.getMain().size());
        System.out.println("ChasseurDeTetes retiree de la main : " + !j1.getMain().contains(cdt));
    }
    private static void testerStratege(Jeu jeu) {
        Joueur j1 = jeu.getJoueurActuel();
        TuileBorne source = null;
        for (TuileBorne b : jeu.getBornes()) {
            if (!b.estControlee() && b.getCartes(j1).isEmpty()) {
                source = b;
                break;
            }
        }
        CarteClan c = new CarteClan(4, Couleur.BLEU);
        source.ajouterCarte(j1, c);
        Stratege s = new Stratege();
        j1.getMain().add(s);
        j1.poseCarte(new Coup(s, source, j1));

        boolean deplacee = false;
        for (TuileBorne b : jeu.getBornes()) {
            if (b != source && b.getCartes(j1).contains(c)) {
                deplacee = true;
                break;
            }
        }
        System.out.println("Stratege retire de source : " + !source.getCartes(j1).contains(c));
        System.out.println("Stratege deplace vers autre borne : " + deplacee);
    }

    private static void testerBanshee(Jeu jeu) {
        Joueur j1 = jeu.getJoueurActuel();
        Joueur j2 = jeu.getJoueurSuivant(j1);
        TuileBorne borne = new TuileBorne(8);
        CarteClan c = new CarteClan(9, Couleur.ROUGE);
        borne.ajouterCarte(j2, c);

        Banshee banshee = new Banshee();
        boolean ok = banshee.appliquerEffet(j2, borne, c);
        boolean retiree = !borne.getCartes(j2).contains(c);
        boolean dansDefausse = jeu.getDefausse().contains(c);

        // Verification via poseCarte (ne doit pas poser Banshee sur la borne)
        CarteClan c2 = new CarteClan(7, Couleur.BLEU);
        borne.ajouterCarte(j2, c2);
        Banshee bansheePosee = new Banshee();
        j1.getMain().add(bansheePosee);
        j1.poseCarte(new Coup(bansheePosee, borne, j1));
        boolean pasSurBorne = !borne.getCartes(j1).contains(bansheePosee);
        boolean defaussePose = jeu.getDefausse().contains(c2) && jeu.getDefausse().contains(bansheePosee);

        System.out.println("Banshee effet OK : " + (ok && retiree && dansDefausse && pasSurBorne && defaussePose));
    }

    private static void testerTraitre(Jeu jeu) {
        Joueur j1 = jeu.getJoueurActuel();
        Joueur j2 = jeu.getJoueurSuivant(j1);
        TuileBorne borneSource = new TuileBorne(6);
        TuileBorne borneDest = new TuileBorne(7);
        CarteClan c = new CarteClan(8, Couleur.BLEU);
        Joker joker = new Joker();
        borneSource.ajouterCarte(j2, c);
        borneSource.ajouterCarte(j2, joker);

        Traitre traitre = new Traitre();
        boolean refuseTactique = !traitre.appliquerEffet(j1, j2, borneSource, joker, borneDest);
        boolean ok = traitre.appliquerEffet(j1, j2, borneSource, c, borneDest);
        boolean retiree = !borneSource.getCartes(j2).contains(c);
        boolean ajoutee = borneDest.getCartes(j1).contains(c);

        // Verification via poseCarte (ne doit pas poser Traitre sur la borne)
        Traitre traitrePose = new Traitre();
        j1.getMain().add(traitrePose);
        j1.poseCarte(new Coup(traitrePose, borneDest, j1));
        boolean traitrePasSurBorne = !borneDest.getCartes(j1).contains(traitrePose) && jeu.getDefausse().contains(traitrePose);

        System.out.println("Traitre effet OK : " + (refuseTactique && ok && retiree && ajoutee && traitrePasSurBorne));
    }
}
