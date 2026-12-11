package tn.esprit.autolocapi.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ClientResponseDto {
    private Long idClient;
    private String nom;
    private String prenom;
    private String telephone;
}