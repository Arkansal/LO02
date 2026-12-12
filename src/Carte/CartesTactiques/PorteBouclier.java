package Carte.CartesTactiques;

public class PorteBouclier extends CarteElite {

    public PorteBouclier() {
        super("Porte-Bouclier");
    }

    @Override
    public void appliquerEffet() {
        this.couleur = demanderCouleur();
        this.numero = demanderNumero(1, 3);
    }
}
