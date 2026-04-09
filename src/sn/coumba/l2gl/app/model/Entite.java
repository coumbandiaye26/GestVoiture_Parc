package sn.coumba.l2gl.app.model;

public abstract class Entite {
    protected final int id;

    public Entite(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("Erreur : l'id doit être strictement positif.");
        }
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public abstract void afficher();
}