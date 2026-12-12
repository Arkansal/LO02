package Carte.CartesTactiques;

public class Joker extends CarteElite {

    public Joker() {
        super("Joker");
    }

    @Override
    public void appliquerEffet() {
        this.couleur = demanderCouleur();
        this.numero = demanderNumero(1, 9);
    }
}
