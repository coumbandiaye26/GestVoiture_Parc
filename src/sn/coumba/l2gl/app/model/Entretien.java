package sn.coumba.l2gl.app.model;

public class Entretien extends Entite {
    private String libelle;
    private int cout;

    public Entretien(int id, String libelle, int cout) {
        super(id);

        if (libelle == null || libelle.isBlank()) {
            throw new IllegalArgumentException("Erreur : le libellé de l'entretien est obligatoire.");
        }
        if (cout < 0) {
            throw new IllegalArgumentException("Erreur : le coût de l'entretien ne peut pas être négatif.");
        }
        this.libelle = libelle;
        this.cout = cout;
    }

    public String getLibelle() {
        return libelle;
    }
    public int getCout() {
        return cout;
    }

    @Override
    public void afficher() {
        System.out.println("Entretien [ID=" + id +
                ", Libellé=" + libelle +
                ", Coût=" + cout + " FCFA]");
    }
    @Overridepackage sn.coumba.l2gl.app.model;

public class Entretien extends Entite {
    private String libelle;
    private int cout;

    public Entretien(Long id, String libelle, int cout) {
        super(id);

        if (libelle == null || libelle.isBlank()) {
            throw new IllegalArgumentException("Erreur : le libellé de l'entretien est obligatoire.");
        }
        if (cout < 0) {
            throw new IllegalArgumentException("Erreur : le coût de l'entretien ne peut pas être négatif.");
        }

        this.libelle = libelle;
        this.cout = cout;
    }

    public String getLibelle() {
        return libelle;
    }

    public int getCout() {
        return cout;
    }

    @Override
    public void afficher() {
        System.out.println("Entretien [ID=" + id +
                ", Libellé=" + libelle +
                ", Coût=" + cout + " FCFA]");
    }

    @Override
    public String toString() {
        return "Entretien [ID=" + id + ", Libellé=" + libelle + ", Coût=" + cout + " FCFA]";
    }
}
    public String toString() {
        return "Entretien [ID=" + id + ", Libellé=" + libelle + ", Coût=" + cout + " FCFA]";
    }
}