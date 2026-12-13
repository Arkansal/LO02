import Jeu.Jeu;
import java.io.ByteArrayInputStream;
import java.io.File;

public class TestSauvegarde {
    public static void main(String[] args) throws Exception {
        System.setIn(new ByteArrayInputStream("1\n2\n3\n".getBytes()));
        Jeu jeu = Jeu.getInstance();

        String chemin = "/tmp/save_test.ser";
        jeu.sauvegarder(chemin);

        File fichier = new File(chemin);
        System.out.println("Fichier cree : " + fichier.exists());

        Jeu jeuCharge = Jeu.charger(chemin);
        System.out.println("Jeu charge non null : " + (jeuCharge != null));
        System.out.println("Singleton mis a jour : " + (Jeu.getInstance() == jeuCharge));

        fichier.delete();
    }
}
