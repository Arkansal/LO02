import Jeu.*;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("1 : Nouvelle partie");
        System.out.println("2 : Charger une partie");
        int choix = sc.nextInt();

        Jeu jeu;
        if (choix == 2) {
            try {
                jeu = Jeu.charger("sauvegarde.ser");
                System.out.println("Partie chargee !");
            } catch (Exception e) {
                System.out.println("Impossible de charger la sauvegarde, nouvelle partie lancee.");
                jeu = Jeu.getInstance();
            }
        } else {
            jeu = Jeu.getInstance();
        }

        jeu.lancer();
    }
}
