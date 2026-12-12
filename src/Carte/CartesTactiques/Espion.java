package Carte.CartesTactiques;

public class Espion extends CarteElite {

    public Espion() {
        super("Espion");
        this.numero = 7;
    }

    @Override
    public void appliquerEffet() {
        this.couleur = demanderCouleur();
        this.numero = 7;
    }
}
