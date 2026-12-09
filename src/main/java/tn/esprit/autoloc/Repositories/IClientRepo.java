package tn.esprit.autoloc.Repositories;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import tn.esprit.autoloc.Entities.Client;

import java.util.List;
import java.util.Optional;

@Repository
public interface IClientRepo extends JpaRepository<Client,Long> {
    Client save(Client client);
    Optional<Client> findById(Long id);

    // Atelier JPQL - scénario 4 : nombre de réservations de chaque client (JOIN + COUNT + GROUP BY)
    // chaque ligne = [nom, prénom, nombre de réservations]
    @Query("SELECT c.nom, c.prenom, COUNT(r) FROM Client c JOIN c.reservations r GROUP BY c.idClient, c.nom, c.prenom")
    List<Object[]> countReservationsByClient();
}
