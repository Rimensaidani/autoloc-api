package tn.esprit.autolocapi.dto;

import lombok.*;
import tn.esprit.autolocapi.domain.StatutReservation;
import java.time.LocalDate;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class ReservationResponseDto {
    private Long idReservation;
    private LocalDate dateDebut;
    private LocalDate dateFin;
    private StatutReservation statut;

    private String nomClient;
    private String prenomClient;

    private String marqueVehicule;
    private String modeleVehicule;
    private String immatriculationVehicule;
}