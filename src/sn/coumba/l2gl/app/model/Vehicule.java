package sn.coumba.l2gl.app.model;

import java.util.Objects;

public class Vehicule extends Entite {
    private String immatriculation;
    private String marque;
    private int kilometrage;
    private boolean disponible;
    private boolean enPanne;
    private int annee;
    private Etat etat;

    public Vehicule(Long id, String immatriculation, String marque, int kilometrage, boolean disponible, boolean enPanne, int annee, Etat etat) {
        super(id);

        if (immatriculation == null || immatriculation.isBlank()) {
            throw new IllegalArgumentException("Erreur : l'immatriculation du véhicule est obligatoire.");
        }
        if (marque == null || marque.isBlank()) {
            throw new IllegalArgumentException("Erreur : la marque du véhicule est obligatoire.");
        }
        if (kilometrage < 0) {
            throw new IllegalArgumentException("Erreur : le kilométrage ne peut pas être négatif.");
        }
        if (annee <= 0) {
            throw new IllegalArgumentException("Erreur : l'année du véhicule est invalide.");
        }
        if (etat == null) {
            throw new IllegalArgumentException("Erreur : l'état du véhicule est obligatoire.");
        }

        this.immatriculation = immatriculation;
        this.marque = marque;
        this.kilometrage = kilometrage;
        this.disponible = disponible;
        this.enPanne = enPanne;
        this.annee = annee;
        this.etat = etat;
    }

    public String getImmatriculation() {
        return immatriculation;
    }

    public String getMarque() {
        return marque;
    }

    public int getKilometrage() {
        return kilometrage;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public boolean isEnPanne() {
        return enPanne;
    }

    public int getAnnee() {
        return annee;
    }

    public Etat getEtat() {
        return etat;
    }

    public void setKilometrage(int kilometrage) {
        if (kilometrage < 0) {
            throw new IllegalArgumentException("Erreur : le kilométrage ne peut pas être négatif.");
        }
        this.kilometrage = kilometrage;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    public void setEnPanne(boolean enPanne) {
        this.enPanne = enPanne;
    }

    public void setEtat(Etat etat) {
        if (etat == null) {
            throw new IllegalArgumentException("Erreur : l'état du véhicule ne peut pas être nul.");
        }
        this.etat = etat;
    }

    @Override
    public void afficher() {
        System.out.println("Véhicule [ID=" + id +
                ", Immatriculation=" + immatriculation +
                ", Marque=" + marque +
                ", Kilométrage=" + kilometrage + " km" +
                ", Disponible=" + disponible +
                ", En panne=" + enPanne +
                ", Année=" + annee +
                ", Etat=" + etat + "]");
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Vehicule vehicule = (Vehicule) o;
        return Objects.equals(immatriculation, vehicule.immatriculation);
    }

    @Override
    public int hashCode() {
        return Objects.hash(immatriculation);
    }

    @Override
    public String toString() {
        return immatriculation + " - " + marque + " - " + kilometrage + " km - " + annee +
                " - disponible: " + disponible +
                " - en panne: " + enPanne +
                " - etat: " + etat;
    }
}