import Jeu.*;
import java.io.IOException;

public class App {
    private static int lireChoixMenu() {
        StringBuilder sb = new StringBuilder();
        try {
            int b;
            while ((b = System.in.read()) != -1) {
                if (b == '\n') {
                    break;
                }
                if (b != '\r') {
                    sb.append((char) b);
                }
            }
        } catch (IOException e) {
            return 1;
        }
        try {
            return Integer.parseInt(sb.toString().trim());
        } catch (NumberFormatException e) {
            return 1;
        }
    }

    public static void main(String[] args) {
        System.out.println("1 : Nouvelle partie");
        System.out.println("2 : Charger une partie");
        int choix = lireChoixMenu();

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
