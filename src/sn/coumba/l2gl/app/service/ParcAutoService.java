package sn.coumba.l2gl.app.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Optional;
import java.util.stream.Collectors;

import sn.coumba.l2gl.app.model.Action;
import sn.coumba.l2gl.app.model.Comparaison;
import sn.coumba.l2gl.app.model.Entretien;
import sn.coumba.l2gl.app.model.EtatVehicule;
import sn.coumba.l2gl.app.model.LigneRapport;
import sn.coumba.l2gl.app.model.Location;
import sn.coumba.l2gl.app.model.Test;
import sn.coumba.l2gl.app.model.Transformation;
import sn.coumba.l2gl.app.model.Vehicule;

public class ParcAutoService {

    private List<Vehicule> vehicules;
    private Map<String, Vehicule> indexParImmat;
    private Map<Long, List<Entretien>> entretiensParVehiculeId;
    private List<Location> locations;

    public ParcAutoService() {
        vehicules = new ArrayList<>();
        indexParImmat = new HashMap<>();
        entretiensParVehiculeId = new HashMap<>();
        locations = new ArrayList<>();
    }

    // =========================
    // GESTION DES VEHICULES
    // =========================

    public boolean ajouterVehicule(Vehicule v) {
        if (v == null || v.getImmatriculation() == null || v.getImmatriculation().isEmpty()) {
            return false;
        }

        if (indexParImmat.containsKey(v.getImmatriculation())) {
            return false;
        }

        vehicules.add(v);
        indexParImmat.put(v.getImmatriculation(), v);
        return true;
    }

    public boolean supprimerVehicule(String immat) {
        Vehicule v = indexParImmat.get(immat);

        if (v == null) {
            return false;
        }

        vehicules.remove(v);
        indexParImmat.remove(immat);

        // Supprimer aussi ses entretiens
        entretiensParVehiculeId.remove(v.getId());

        // Supprimer aussi ses locations
        locations.removeIf(l -> l.getVehiculeId().equals(v.getId()));

        return true;
    }

    public Vehicule rechercher(String immat) {
        return indexParImmat.get(immat);
    }

    public List<Vehicule> getVehicules() {
        return vehicules;
    }

    public Set<Vehicule> vehiculesUniques() {
        return new HashSet<>(vehicules);
    }

    // =========================
    // OPTIONAL (éviter les null)
    // =========================

    public Optional<Vehicule> rechercherOpt(String immat) {
        if (immat == null || immat.isBlank()) {
            return Optional.empty();
        }
        return Optional.ofNullable(indexParImmat.get(immat));
    }

    // 1) Usage de orElse
    public Vehicule rechercherOuDefaut(String immat) {
        return rechercherOpt(immat)
                .orElse(new Vehicule(999L, "INCONNU", "INCONNU", 0, false, false, 2000, EtatVehicule.INDISPONIBLE));
    }

    // 2) Usage de orElseThrow
    public Vehicule rechercherOuErreur(String immat) {
        return rechercherOpt(immat)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Erreur : aucun véhicule trouvé avec l'immatriculation " + immat + "."
                ));
    }

    // 3) Usage de ifPresent
    public void afficherSiExiste(String immat) {
        rechercherOpt(immat)
                .ifPresent(v -> {
                    System.out.println("Véhicule trouvé :");
                    v.afficher();
                });
    }

    // =========================
    // GESTION DES ENTRETIENS
    // =========================

    public void ajouterEntretien(Entretien e) {
        if (e == null || e.getVehiculeId() == null) {
            return;
        }

        List<Entretien> liste = entretiensParVehiculeId.get(e.getVehiculeId());

        if (liste == null) {
            liste = new ArrayList<>();
            entretiensParVehiculeId.put(e.getVehiculeId(), liste);
        }

        liste.add(e);
    }

    public List<Entretien> getEntretiens(Long vehiculeId) {
        List<Entretien> liste = entretiensParVehiculeId.get(vehiculeId);

        if (liste == null) {
            return new ArrayList<>();
        }

        return liste;
    }

    // =========================
    // GESTION DES LOCATIONS
    // =========================

    public boolean demarrerLocation(Location location) {
        if (location == null) {
            return false;
        }

        Vehicule vehicule = vehicules.stream()
                .filter(v -> v.getId().equals(location.getVehiculeId()))
                .findFirst()
                .orElse(null);

        if (vehicule == null) {
            return false;
        }

        if (vehicule.getEtat() != EtatVehicule.DISPONIBLE) {
            return false;
        }

        vehicule.setEtat(EtatVehicule.EN_LOCATION);
        vehicule.setDisponible(false);
        locations.add(location);

        return true;
    }

    public boolean terminerLocation(Long locationId, LocalDate dateFin) {
        Optional<Location> optLocation = locations.stream()
                .filter(l -> l.getId().equals(locationId))
                .findFirst();

        if (optLocation.isEmpty()) {
            return false;
        }

        Location location = optLocation.get();

        if (location.estTerminee()) {
            return false;
        }

        location.terminer(dateFin);

        Vehicule vehicule = vehicules.stream()
                .filter(v -> v.getId().equals(location.getVehiculeId()))
                .findFirst()
                .orElse(null);

        if (vehicule != null) {
            if (vehicule.isEnPanne()) {
                vehicule.setEtat(EtatVehicule.EN_PANNE);
                vehicule.setDisponible(false);
            } else {
                vehicule.setEtat(EtatVehicule.DISPONIBLE);
                vehicule.setDisponible(true);
            }
        }

        return true;
    }

    public List<Location> getLocations() {
        return locations;
    }

    public long dureeTotaleLocationVehicule(Long vehiculeId) {
        return locations.stream()
                .filter(l -> l.getVehiculeId().equals(vehiculeId))
                .mapToLong(Location::dureeJours)
                .sum();
    }

    // =========================
    // MÉTHODES FONCTIONNELLES
    // =========================

    public List<Vehicule> filtrerVehicules(List<Vehicule> src, Test<Vehicule> regle) {
        List<Vehicule> resultat = new ArrayList<>();

        for (Vehicule v : src) {
            if (regle.tester(v)) {
                resultat.add(v);
            }
        }
        return resultat;
    }

    public List<String> mapperVehicules(List<Vehicule> src, Transformation<Vehicule, String> f) {
        List<String> resultat = new ArrayList<>();

        for (Vehicule v : src) {
            resultat.add(f.transformer(v));
        }

        return resultat;
    }

    public void appliquerSurVehicules(List<Vehicule> src, Action<Vehicule> action) {
        for (Vehicule v : src) {
            action.executer(v);
        }
    }

    public void trierVehicules(List<Vehicule> src, Comparaison<Vehicule> cmp) {
        for (int i = 0; i < src.size() - 1; i++) {
            for (int j = 0; j < src.size() - 1 - i; j++) {
                if (cmp.comparer(src.get(j), src.get(j + 1)) > 0) {
                    Vehicule temp = src.get(j);
                    src.set(j, src.get(j + 1));
                    src.set(j + 1, temp);
                }
            }
        }
    }

    // =========================
    // MÉTHODES AVEC STREAM
    // =========================

    public List<Vehicule> getVehiculesDisponiblesStream() {
        return vehicules.stream()
                .filter(Vehicule::isDisponible)
                .collect(Collectors.toList());
    }

    public List<String> getImmatriculationsTrieesStream() {
        return vehicules.stream()
                .map(Vehicule::getImmatriculation)
                .sorted()
                .collect(Collectors.toList());
    }

    public List<Vehicule> getTop3KilometrageStream() {
        return vehicules.stream()
                .sorted((v1, v2) -> Integer.compare(v2.getKilometrage(), v1.getKilometrage()))
                .limit(3)
                .collect(Collectors.toList());
    }

    // =========================
    // STATISTIQUES & REGROUPEMENTS
    // =========================

    public double kilometrageMoyen() {
        return vehicules.stream()
                .mapToInt(Vehicule::getKilometrage)
                .average()
                .orElse(0.0);
    }

    public Map<String, Long> nombreParEtat() {
        return vehicules.stream()
                .collect(Collectors.groupingBy(
                        v -> {
                            if (v.isEnPanne()) return "En panne";
                            else if (v.getEtat() == EtatVehicule.EN_LOCATION) return "En location";
                            else if (v.isDisponible()) return "Disponible";
                            else return "Indisponible";
                        },
                        Collectors.counting()
                ));
    }

    public Map<Long, Integer> coutsEntretienParVehicule() {
        return entretiensParVehiculeId.entrySet().stream()
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        e -> e.getValue().stream()
                                .mapToInt(Entretien::getCout)
                                .sum()
                ));
    }

    // =========================
    // DTO REPORTING (record)
    // =========================

    public List<LigneRapport> genererRapport() {
        return vehicules.stream()
                .map(v -> new LigneRapport(
                        v.getImmatriculation(),
                        v.getMarque(),
                        v.getEtat(),
                        v.getKilometrage()
                ))
                .collect(Collectors.toList());
    }

    // =========================
    // RÈGLE "À RÉVISER" (lambda)
    // =========================

    public List<Vehicule> vehiculesAReviser() {
        int anneeActuelle = LocalDate.now().getYear();

        return filtrerVehicules(vehicules, v -> {
            int age = anneeActuelle - v.getAnnee();
            long dureeLocation = dureeTotaleLocationVehicule(v.getId());

            return v.getKilometrage() > 100000
                    || age > 5
                    || dureeLocation > 30;
        });
    }
}