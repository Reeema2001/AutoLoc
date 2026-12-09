package tn.esprit.autoloc.Repositories;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import tn.esprit.autoloc.Entities.StatutVehicule;
import tn.esprit.autoloc.Entities.Vehicule;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface IVehiculeRepo extends JpaRepository<Vehicule,Long> {
    List<Vehicule> findByTarifJournalierGreaterThanEqual(BigDecimal tarifJournalier);

    // Atelier Keywords - scénario 1 : véhicules d'une marque précise
    // SELECT * FROM vehicule WHERE marque = :marque
    List<Vehicule> findByMarque(String marque);

    // Atelier Keywords - scénario 5 : véhicules dont la marque contient une chaîne
    // SELECT * FROM vehicule WHERE marque LIKE '%:marque%'
    List<Vehicule> findByMarqueContaining(String marque);

    // Atelier Keywords - scénario 8 : véhicules dont le tarif est supérieur à une valeur
    // SELECT * FROM vehicule WHERE tarif_journalier > :tarif
    List<Vehicule> findByTarifJournalierGreaterThan(BigDecimal tarifJournalier);

    // Atelier Keywords - scénario 11 : véhicules d'une marque ET d'un statut donnés
    // SELECT * FROM vehicule WHERE marque = :marque AND statut = :statut
    List<Vehicule> findByMarqueAndStatut(String marque, StatutVehicule statut);

    // Atelier Keywords - scénario 17 : véhicules d'un statut, triés par tarif croissant
    // SELECT * FROM vehicule WHERE statut = :statut ORDER BY tarif_journalier ASC
    List<Vehicule> findByStatutOrderByTarifJournalierAsc(StatutVehicule statut);

    // Atelier JPQL - scénario 1 : véhicules appartenant à une agence donnée (JPQL avec jointure)
    @Query("SELECT v FROM Vehicule v JOIN v.agence a WHERE a.idAgence = :idAgence")
    List<Vehicule> getVehiculesByAgence(@Param("idAgence") Long idAgence);
}
