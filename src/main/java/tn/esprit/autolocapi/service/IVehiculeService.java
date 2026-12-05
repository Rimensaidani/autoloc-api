package tn.esprit.autolocapi.service;

import tn.esprit.autolocapi.domain.CategorieVehicule;
import tn.esprit.autolocapi.domain.StatutVehicule;
import tn.esprit.autolocapi.domain.Vehicule;

import java.math.BigDecimal;
import java.util.List;

public interface IVehiculeService {
    public Vehicule ajouterVehicule(Vehicule vehicule);
    public Vehicule modifierVehicule(Vehicule vehicule);
    public Vehicule getVehiculeById(Long id);
    public List<Vehicule> getAllVehicule();
    public void supprimerVehiculeById(Long id);
    public Vehicule affecterEquipement(Long idVehicule, Long idEquipement);
    public Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement);
    List<Vehicule> tarifSuperieurA(BigDecimal tarif);
    List<Vehicule> tarifInferieurA(BigDecimal tarif);
    List<Vehicule> tarifSuperieurOuEgalA(BigDecimal tarif);


    List<Vehicule> parMarque(String marque);
    List<Vehicule> parStatut(StatutVehicule statut);
    List<Vehicule> marqueContient(String marque);
    List<Vehicule> modeleCommencePar(String debut);
    List<Vehicule> parMarqueEtStatut(String marque, StatutVehicule statut);
    List<Vehicule> parCategories(List<CategorieVehicule> categories);
    List<Vehicule> parMarqueEtTarifInferieur(String marque, BigDecimal tarif);

    List<Vehicule> getVehiculesByAgence(Long idAgence);
}
