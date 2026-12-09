package tn.esprit.autoloc.RestController;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.Entities.Vehicule;
import tn.esprit.autoloc.Services.IVehicule;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/Vehicule")
@RequiredArgsConstructor
@Tag(name="Gestion Vehicule")
public class VehiculeController {
    private final IVehicule iVehicule;

    @Operation(description="ajouter un objet véhicule dans la BD")

    @PostMapping("/AddVehicule")
    public Vehicule ajouterVehicule(@Valid @RequestBody Vehicule vehicule){
        return iVehicule.ajouterVehicule(vehicule);
    }


    @Operation(description="Récuperer la liste des véhicules")
    @GetMapping("/GetAll")
    public List<Vehicule> getAll(){
        return iVehicule.recupererVehicules();
    }
    @Operation(description="Récuperer un véhicule par son id")
    @GetMapping("/GetVehicule/{id}")
    public Vehicule getVehicule(@PathVariable Long id){
        return iVehicule.recupererVehiculeById(id);
    }
    @Operation(description="supprimer un véhicule par son id")
    @DeleteMapping("/DeleteVehicule/{id}")
    public void deleteVehicule(@PathVariable Long id){
         iVehicule.supprimerVehicule(id);
    }
    @Operation(description="modifier un objet véhicule dans la BD")
    @PutMapping("/EditVehicule/{id}")
    public Vehicule updateVehicule(@PathVariable Long id, @RequestBody Vehicule vehicule){
        vehicule.setIdVehicule(id);
        return iVehicule.modifierVehicule(vehicule);
    }

    @Operation(description="affecter un véhicule à une agence")
    @PutMapping("/affecterVehicule/{idVehicule}/{idAgence}")
    public Vehicule affecterVehicule(@PathVariable Long idVehicule, @PathVariable Long idAgence){
        return iVehicule.affecterVehicule(idVehicule, idAgence);
    }
    @Operation(description="affecter un équipement à un véhicule")
    @PutMapping("/affecterEquipement/{idVehicule}/{idEquipement}")
    public Vehicule affecterEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement){
        return iVehicule.affecterEquipement(idVehicule, idEquipement);
    }
    @Operation(description="désaffecter un équipement d'un véhicule")
    @PutMapping("/desaffecterEquipement/{idVehicule}/{idEquipement}")
    public Vehicule desaffecterEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement){
        return iVehicule.desaffecterEquipement(idVehicule, idEquipement);
    }

    // ===== Atelier Keywords (méthodes dérivées Spring Data JPA) =====

    @Operation(description="Scénario 1 : récupérer les véhicules d'une marque précise")
    @GetMapping("/GetVehiculesByMarque/{marque}")
    public List<Vehicule> getVehiculesByMarque(@PathVariable String marque){
        return iVehicule.recupererVehiculesParMarque(marque);
    }

    @Operation(description="Scénario 5 : récupérer les véhicules dont la marque contient une chaîne saisie")
    @GetMapping("/GetVehiculesMarqueContient/{marque}")
    public List<Vehicule> getVehiculesMarqueContient(@PathVariable String marque){
        return iVehicule.recupererVehiculesParMarqueContenant(marque);
    }

    @Operation(description="Scénario 8 : récupérer les véhicules dont le tarif journalier est supérieur à une valeur (ex. 100)")
    @GetMapping("/GetVehiculesTarifSuperieur/{tarif}")
    public List<Vehicule> getVehiculesTarifSuperieur(@PathVariable BigDecimal tarif){
        return iVehicule.recupererVehiculesTarifSuperieurA(tarif);
    }

    @Operation(description="Scénario 11 : récupérer les véhicules d'une marque donnée ET ayant le statut DISPONIBLE")
    @GetMapping("/GetVehiculesDisponiblesByMarque/{marque}")
    public List<Vehicule> getVehiculesDisponiblesByMarque(@PathVariable String marque){
        return iVehicule.recupererVehiculesDisponiblesParMarque(marque);
    }

    @Operation(description="Scénario 17 : afficher les véhicules disponibles classés par tarif croissant")
    @GetMapping("/GetVehiculesDisponiblesTriesParTarif")
    public List<Vehicule> getVehiculesDisponiblesTriesParTarif(){
        return iVehicule.recupererVehiculesDisponiblesTriesParTarif();
    }

    // ===== Atelier JPQL (requêtes @Query) =====

    @Operation(description="Atelier JPQL - scénario 1 : afficher les véhicules appartenant à une agence donnée")
    @GetMapping("/GetVehiculesByAgence/{idAgence}")
    public List<Vehicule> getVehiculesByAgence(@PathVariable Long idAgence){
        return iVehicule.recupererVehiculesParAgence(idAgence);
    }

}
