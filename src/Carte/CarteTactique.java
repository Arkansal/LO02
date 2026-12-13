package Carte;

public abstract class CarteTactique extends Carte {
    public String name;

    public CarteTactique(String s) {
        this.name = s;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String s) {
        this.name = s;
    }

    public abstract void appliquerEffet();
    //TODO : Ajouter Jeu dans les arguments de la méthodes, ajouter toutes les cartes tactiques

    @Override
    public String toString() {
        return "Tactique : " + this.name;
    }
}
