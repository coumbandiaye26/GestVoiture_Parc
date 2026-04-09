package sn.coumba.l2gl.app.model;

public class Conducteur extends Entite {
    private String nom;
    private String permis;

    public Conducteur(int id, String nom, String permis) {
        super(id);

        if (nom == null |package sn.coumba.l2gl.app.model;

public class Conducteur extends Entite {
    private String nom;
    private String permis;

    public Conducteur(Long id, String nom, String permis) {
        super(id);

        if (nom == null || nom.isBlank()) {
            throw new IllegalArgumentException("Erreur : le nom du conducteur est obligatoire.");
        }
        if (permis == null || permis.isBlank()) {
            throw new IllegalArgumentException("Erreur : le permis du conducteur est obligatoire.");
        }

        this.nom = nom;
        this.permis = permis;
    }

    public String getNom() {
        return nom;
    }

    public String getPermis() {
        return permis;
    }

    @Override
    public void afficher() {
        System.out.println("Conducteur [ID=" + id +
                ", Nom=" + nom +
                ", Permis=" + permis + "]");
    }

    @Override
    public String toString() {
        return "Conducteur [ID=" + id + ", Nom=" + nom + ", Permis=" + permis + "]";
    }
}| nom.isBlank()) {
            throw new IllegalArgumentException("Erreur : le nom du conducteur est obligatoire.");
        }
        if (permis == null || permis.isBlank()) {
            throw new IllegalArgumentException("Erreur : le permis du conducteur est obligatoire.");
        }

        this.nom = nom;
        this.permis = permis;
    }

    public String getNom() {
        return nom;
    }
    public String getPermis() {
        return permis;
    }
    @Override
    public void afficher() {
        System.out.println("Conducteur [ID=" + id +
                ", Nom=" + nom +
                ", Permis=" + permis + "]");
    }
    @Override
    public String toString() {
        return "Conducteur [ID=" + id + ", Nom=" + nom + ", Permis=" + permis + "]";
    }
}