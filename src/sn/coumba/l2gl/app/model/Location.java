package sn.coumba.l2gl.app.model;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Location extends Entite {
    private Long vehiculeId;
    private Long conducteurId;
    private LocalDate dateDebut;
    private LocalDate dateFin;

    public Location(Long id, Long vehiculeId, Long conducteurId, LocalDate dateDebut) {
        super(id);

        if (vehiculeId == null || vehiculeId <= 0) {
            throw new IllegalArgumentException("Erreur : l'id du véhicule est invalide.");
        }
        if (conducteurId == null || conducteurId <= 0) {
            throw new IllegalArgumentException("Erreur : l'id du conducteur est invalide.");
        }
        if (dateDebut == null) {
            throw new IllegalArgumentException("Erreur : la date de début est obligatoire.");
        }

        this.vehiculeId = vehiculeId;
        this.conducteurId = conducteurId;
        this.dateDebut = dateDebut;
        this.dateFin = null;
    }

    public Long getVehiculeId() {
        return vehiculeId;
    }

    public Long getConducteurId() {
        return conducteurId;
    }

    public LocalDate getDateDebut() {
        return dateDebut;
    }

    public LocalDate getDateFin() {
        return dateFin;
    }

    public void terminer(LocalDate fin) {
        if (fin == null) {
            throw new IllegalArgumentException("Erreur : la date de fin est obligatoire.");
        }
        if (fin.isBefore(dateDebut)) {
            throw new IllegalArgumentException("Erreur : la date de fin ne peut pas être avant la date de début.");
        }
        if (dateFin != null) {
            throw new IllegalStateException("Erreur : cette location est déjà terminée.");
        }

        this.dateFin = fin;
    }

    public long dureeJours() {
        LocalDate finEffective = (dateFin == null) ? LocalDate.now() : dateFin;
        return ChronoUnit.DAYS.between(dateDebut, finEffective);
    }

    public boolean estTerminee() {
        return dateFin != null;
    }

    @Override
    public void afficher() {
        System.out.println("Location [ID=" + id +
                ", VehiculeId=" + vehiculeId +
                ", ConducteurId=" + conducteurId +
                ", Début=" + dateDebut +
                ", Fin=" + (dateFin == null ? "en cours" : dateFin) +
                ", Durée=" + dureeJours() + " jour(s)]");
    }

    @Override
    public String toString() {
        return "Location [ID=" + id +
                ", VehiculeId=" + vehiculeId +
                ", ConducteurId=" + conducteurId +
                ", Début=" + dateDebut +
                ", Fin=" + (dateFin == null ? "en cours" : dateFin) +
                ", Durée=" + dureeJours() + " jour(s)]";
    }
}