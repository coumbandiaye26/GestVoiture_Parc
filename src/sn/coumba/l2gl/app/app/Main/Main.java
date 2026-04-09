package sn.coumba.l2gl.app;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

import sn.coumba.l2gl.app.model.Conducteur;
import sn.coumba.l2gl.app.model.Entite;
import sn.coumba.l2gl.app.model.Entretien;
import sn.coumba.l2gl.app.model.EtatVehicule;
import sn.coumba.l2gl.app.model.LigneRapport;
import sn.coumba.l2gl.app.model.Location;
import sn.coumba.l2gl.app.model.Vehicule;
import sn.coumba.l2gl.app.service.ParcAutoService;

public class Main {
    public static void main(String[] args) {

        ParcAutoService service = new ParcAutoService();

        // =========================
        // 1) CREATION DES DONNEES
        // =========================
        Vehicule v1 = new Vehicule(1L, "DK-1234-AA", "Toyota", 85000, true, false, 2020, EtatVehicule.DISPONIBLE);
        Vehicule v2 = new Vehicule(2L, "DK-5678-BB", "Hyundai", 120000, true, false, 2018, EtatVehicule.DISPONIBLE);
        Vehicule v3 = new Vehicule(3L, "DK-9999-CC", "Kia", 60000, true, false, 2016, EtatVehicule.DISPONIBLE);

        Conducteur c1 = new Conducteur(1L, "Hadj Arame Diouf", "PERMIS001");
        Conducteur c2 = new Conducteur(2L, "Mohamed Ndiaye", "PERMIS002");

        service.ajouterVehicule(v1);
        service.ajouterVehicule(v2);
        service.ajouterVehicule(v3);

        // =========================
        // 2) CRUD simple
        // =========================
        System.out.println("===== VEHICULES =====");
        for (Vehicule v : service.getVehicules()) {
            v.afficher();
        }

        System.out.println("\n===== RECHERCHE OPTIONAL =====");
        System.out.println(service.rechercherOuDefaut("DK-1234-AA"));
        System.out.println(service.rechercherOuDefaut("NOT-FOUND"));

        try {
            System.out.println(service.rechercherOuErreur("DK-5678-BB"));
            System.out.println(service.rechercherOuErreur("AUCUN"));
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        service.afficherSiExiste("DK-9999-CC");

        // =========================
        // 3) ENTRETIENS
        // =========================
        service.ajouterEntretien(new Entretien(1L, 1L, "Vidange", 25000));
        service.ajouterEntretien(new Entretien(2L, 1L, "Pneus", 80000));
        service.ajouterEntretien(new Entretien(3L, 2L, "Freins", 60000));

        // =========================
        // 4) LOCATIONS
        // =========================
        Location loc1 = new Location(1L, 1L, 1L, LocalDate.of(2026, 4, 1));
        Location loc2 = new Location(2L, 2L, 2L, LocalDate.of(2026, 3, 1));

        System.out.println("\n===== DEMARRAGE LOCATIONS =====");
        System.out.println("Location 1 démarrée : " + service.demarrerLocation(loc1));
        System.out.println("Location 2 démarrée : " + service.demarrerLocation(loc2));

        System.out.println("\n===== ETAT APRES DEMARRAGE =====");
        for (Vehicule v : service.getVehicules()) {
            v.afficher();
        }

        System.out.println("\n===== FIN LOCATION =====");
        System.out.println("Location 1 terminée : " + service.terminerLocation(1L, LocalDate.of(2026, 4, 8)));

        System.out.println("\n===== LOCATIONS =====");
        for (Location l : service.getLocations()) {
            l.afficher();
        }

        System.out.println("\n===== ETAT APRES FIN =====");
        for (Vehicule v : service.getVehicules()) {
            v.afficher();
        }

        // =========================
        // 5) STATS
        // =========================
        System.out.println("\n===== STATISTIQUES =====");
        System.out.println("Kilométrage moyen : " + service.kilometrageMoyen());

        Map<String, Long> statsEtat = service.nombreParEtat();
        System.out.println("Nombre par état : " + statsEtat);

        Map<Long, Integer> couts = service.coutsEntretienParVehicule();
        System.out.println("Coûts entretien par véhicule : " + couts);

        // =========================
        // 6) RAPPORT FINAL RECORD
        // =========================
        System.out.println("\n===== RAPPORT FINAL =====");
        List<LigneRapport> rapport = service.genererRapport();
        for (LigneRapport ligne : rapport) {
            System.out.println(ligne);
        }

        // =========================
        // 7) LISTE A REVISER
        // =========================
        System.out.println("\n===== VEHICULES A REVISER =====");
        List<Vehicule> aReviser = service.vehiculesAReviser();
        for (Vehicule v : aReviser) {
            v.afficher();
        }

        // =========================
        // 8) DEMO afficher() sur Entite
        // =========================
        System.out.println("\n===== DEMO POLYMORPHISME =====");
        List<Entite> entites = List.of(v1, v2, v3, c1, c2, loc1);
        for (Entite e : entites) {
            e.afficher();
        }
    }
}