package tn.esprit.autoloc.Repositories;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import tn.esprit.autoloc.Entities.Agence;

import java.util.List;

@Repository
public interface IAgenceRepo extends JpaRepository<Agence,Long> {

    // Atelier JPQL - scénario 3 : nombre de véhicules de chaque agence (JOIN + COUNT + GROUP BY)
    // chaque ligne = [nom de l'agence, nombre de véhicules]
    @Query("SELECT a.nom, COUNT(v) FROM Agence a JOIN a.vehicules v GROUP BY a.idAgence, a.nom")
    List<Object[]> countVehiculesByAgence();
}
