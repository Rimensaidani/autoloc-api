package tn.esprit.autolocapi.service;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autolocapi.domain.Agence;
import tn.esprit.autolocapi.repository.AgenceRepository;
import tn.esprit.autolocapi.repository.VehiculeRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.concurrent.TimeUnit;

@Slf4j
@Service
@AllArgsConstructor
public class IAgenceServiceImp implements IAgenceService {

    private final AgenceRepository agenceRepository;
    private final VehiculeRepository vehiculeRepository;
    @Override
    public Agence ajouterAgence(Agence agence) {
        return agenceRepository.save(agence);
    }

    @Override
    public Agence modifierAgence(Agence agence) {
        return agenceRepository.save(agence);
    }

    @Override
    public Agence getAgenceById(Long id) {
        return agenceRepository.findById(id).orElse(null);
    }

    @Override
    public List<Agence> getAllAgence() {
        return agenceRepository.findAll();
    }

    @Override
    public void supprimerAgenceById(Long id) {
        agenceRepository.deleteById(id);
    }

    @Override
    @Transactional
    public Agence ajouterAgenceEtAffecterVehicules(Agence agence) {
        agenceRepository.save(agence);
        agence.getVehicules().forEach(
                vehicule -> {
                    vehicule.setAgence(agence);
                    // côté propriétaire de la relation
                    vehiculeRepository.save(vehicule);
                }
        );
        return agence;
    }


    @Override
    public List<Agence> parVille(String ville) {
        return agenceRepository.findByVille(ville);
    }

    @Override
    public List<Agence> nomSeTerminePar(String fin) {
        return agenceRepository.findByNomEndingWith(fin);
    }

    @Override
    public List<Object[]> countVehiculesByAgence() {
        return agenceRepository.countVehiculesByAgence();
    }

    @Scheduled(fixedDelay = 2, timeUnit = TimeUnit.MINUTES)
    public void suivreNombreAgences() {
        List<Agence> agences = agenceRepository.findAll();
        log.info("[Suivi agences] Nombre total d'agences : {}", agences.size());
        log.info("[Suivi agences] Date et heure : {}", LocalDateTime.now());
    }
}