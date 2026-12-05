package tn.esprit.autolocapi.service;

import tn.esprit.autolocapi.domain.Agence;

import java.util.List;

public interface IAgenceService {
    public Agence ajouterAgence(Agence agence);
    public Agence modifierAgence(Agence agence);
    public Agence getAgenceById(Long id);
    public List<Agence> getAllAgence();
    public void supprimerAgenceById(Long id);
    public Agence ajouterAgenceEtAffecterVehicules(Agence agence);


    List<Agence> parVille(String ville);
    List<Agence> nomSeTerminePar(String fin);

    List<Object[]> countVehiculesByAgence();


}