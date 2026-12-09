package tn.esprit.autoloc.Services;

import tn.esprit.autoloc.Entities.Vehicule;

import java.math.BigDecimal;
import java.util.List;
import java.util.Set;

public interface IVehicule {
    Vehicule ajouterVehicule(Vehicule ve);
    Vehicule modifierVehicule(Vehicule ve);
    void supprimerVehicule(Long idVehicule);
    List<Vehicule> recupererVehicules();
    Set<Vehicule> findVehicules();
    Vehicule recupererVehiculeById (Long idVehicule);
    Vehicule affecterVehicule(Long idVehicule, Long idAgence);
    Vehicule affecterEquipement(Long idVehicule, Long idEquipement);
    Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement);

    // Atelier Keywords (méthodes dérivées)
    List<Vehicule> recupererVehiculesParMarque(String marque);
    List<Vehicule> recupererVehiculesParMarqueContenant(String marque);
    List<Vehicule> recupererVehiculesTarifSuperieurA(BigDecimal tarif);
    List<Vehicule> recupererVehiculesDisponiblesParMarque(String marque);
    List<Vehicule> recupererVehiculesDisponiblesTriesParTarif();

    // Atelier JPQL - scénario 1
    List<Vehicule> recupererVehiculesParAgence(Long idAgence);

}
