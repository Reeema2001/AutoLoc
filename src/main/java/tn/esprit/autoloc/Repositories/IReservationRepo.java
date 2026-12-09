package tn.esprit.autoloc.Repositories;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import tn.esprit.autoloc.Entities.Reservation;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface IReservationRepo extends JpaRepository<Reservation,Long> {

    // Activité DTO - scénario 2 : réservations d'un client (JPQL avec jointure, Chapitre 10)
    // Atelier JPQL - scénario 2 : même requête, renommée selon la signature de l'atelier
    // (avant : findReservationsByClient)
    @Query("SELECT r FROM Reservation r JOIN r.client c WHERE c.idClient = :idClient")
    List<Reservation> getReservationsByClient(@Param("idClient") Long idClient);

    // Atelier Keywords - scénario 14 : réservations dont la date de début est postérieure à une date
    // SELECT * FROM reservation WHERE date_debut > :date
    List<Reservation> findByDateDebutAfter(LocalDate dateDebut);
}
