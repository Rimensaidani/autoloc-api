package tn.esprit.autolocapi.controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autolocapi.domain.CategorieVehicule;
import tn.esprit.autolocapi.domain.StatutVehicule;
import tn.esprit.autolocapi.domain.Vehicule;
import tn.esprit.autolocapi.service.IVehiculeService;

import java.math.BigDecimal;
import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/vehicules")
public class VehiculeController {
    private final IVehiculeService vehiculeService;

    @PostMapping("/ajouterVehicule")
    public Vehicule ajouterVehicule(@RequestBody Vehicule vehicule){
        return vehiculeService.ajouterVehicule(vehicule);
    }
    @PutMapping("/modifierVehicule")
    public Vehicule modifierVehicule(@RequestBody Vehicule vehicule){
        return vehiculeService.modifierVehicule(vehicule);
    }
    @GetMapping("/getAllVehicules")
    public List<Vehicule> getAllVehicule(){
        return vehiculeService.getAllVehicule();
    }
    @GetMapping("/recupererVehicule/{id}")
    public Vehicule getVehiculeById(@PathVariable Long id){
        return vehiculeService.getVehiculeById(id);
    }
    @DeleteMapping("/deleteVehiculeById/{id}")
    public void supprimerVehiculeById(@PathVariable Long id){
         vehiculeService.supprimerVehiculeById(id);
    }


    @PutMapping("/affecterEquipement/{idVehicule}/{idEquipement}")
    public Vehicule affecterEquipement(@PathVariable Long idVehicule,
                                       @PathVariable Long idEquipement) {
        return vehiculeService.affecterEquipement(idVehicule, idEquipement);
    }

    @PutMapping("/desaffecterEquipement/{idVehicule}/{idEquipement}")
    public Vehicule desaffecterEquipement(@PathVariable Long idVehicule,
                                          @PathVariable Long idEquipement) {
        return vehiculeService.desaffecterEquipement(idVehicule, idEquipement);
    }
    // Partie III – Comparaisons numériques

    @GetMapping("/recherche/tarif-superieur")
    public List<Vehicule> tarifSuperieurA(@RequestParam BigDecimal tarif) {
        return vehiculeService.tarifSuperieurA(tarif);
    }

    @GetMapping("/recherche/tarif-inferieur")
    public List<Vehicule> tarifInferieurA(@RequestParam BigDecimal tarif) {
        return vehiculeService.tarifInferieurA(tarif);
    }

    @GetMapping("/recherche/tarif-superieur-egal")
    public List<Vehicule> tarifSuperieurOuEgalA(@RequestParam BigDecimal tarif) {
        return vehiculeService.tarifSuperieurOuEgalA(tarif);
    }

    // Partie I
    @GetMapping("/recherche/marque")
    public List<Vehicule> parMarque(@RequestParam String marque) {
        return vehiculeService.parMarque(marque);
    }

    @GetMapping("/recherche/statut")
    public List<Vehicule> parStatut(@RequestParam StatutVehicule statut) {
        return vehiculeService.parStatut(statut);
    }

    // Partie II
    @GetMapping("/recherche/marque-contient")
    public List<Vehicule> marqueContient(@RequestParam String marque) {
        return vehiculeService.marqueContient(marque);
    }

    @GetMapping("/recherche/modele-commence")
    public List<Vehicule> modeleCommencePar(@RequestParam String debut) {
        return vehiculeService.modeleCommencePar(debut);
    }

    // Partie IV
    @GetMapping("/recherche/marque-statut")
    public List<Vehicule> parMarqueEtStatut(@RequestParam String marque,
                                            @RequestParam StatutVehicule statut) {
        return vehiculeService.parMarqueEtStatut(marque, statut);
    }

    @GetMapping("/recherche/categories")
    public List<Vehicule> parCategories(@RequestParam List<CategorieVehicule> categories) {
        return vehiculeService.parCategories(categories);
    }

    @GetMapping("/recherche/marque-tarif-inferieur")
    public List<Vehicule> parMarqueEtTarifInferieur(@RequestParam String marque,
                                                    @RequestParam BigDecimal tarif) {
        return vehiculeService.parMarqueEtTarifInferieur(marque, tarif);
    }

    @GetMapping("/jpql/agence/{idAgence}")
    public List<Vehicule> getVehiculesByAgence(@PathVariable Long idAgence) {
        return vehiculeService.getVehiculesByAgence(idAgence);
    }

}
