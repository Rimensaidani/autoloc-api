package tn.esprit.autolocapi.controller;

import lombok.AllArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autolocapi.domain.Reservation;
import tn.esprit.autolocapi.dto.ReservationResponseDto;
import tn.esprit.autolocapi.service.IReservationService;

import java.time.LocalDate;
import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/api/reservations")
public class ReservationController {
    private final IReservationService reservationService;

    @PostMapping("/ajouterReservation")
    public Reservation ajouterReservation(@RequestBody Reservation reservation) {
        return reservationService.ajouterReservation(reservation);
    }

    @PutMapping("/modifierReservation")
    public Reservation modifierReservation(@RequestBody Reservation reservation) {
        return reservationService.modifierReservation(reservation);
    }

    @GetMapping("/getAllReservations")
    public List<Reservation> getAllReservation() {
        return reservationService.getAllReservation();
    }

    @GetMapping("/recupererReservation/{id}")
    public Reservation getReservationById(@PathVariable Long id) {
        return reservationService.getReservationById(id);
    }

    @DeleteMapping("/deleteReservationById/{id}")
    public void supprimerReservationById(@PathVariable Long id) {
        reservationService.supprimerReservationById(id);
    }


    @GetMapping("/recherche/debut-apres")
    public List<Reservation> debutApres(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return reservationService.debutApres(date);
    }

    @GetMapping("/recherche/fin-avant")
    public List<Reservation> finAvant(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return reservationService.finAvant(date);
    }

    @GetMapping("/jpql/client/{idClient}")
    public List<Reservation> getReservationsByClient(@PathVariable Long idClient) {
        return reservationService.getReservationsByClient(idClient);
    }

    @GetMapping("/jpql/count-par-client")
    public List<Object[]> countReservationsByClient() {
        return reservationService.countReservationsByClient();
    }

    @GetMapping
    public List<ReservationResponseDto> getAllReservationsDto() {
        return reservationService.getAllReservationsDto();
    }

    @GetMapping("/client/{idClient}")
    public List<ReservationResponseDto> getReservationsDtoByClient(@PathVariable Long idClient) {
        return reservationService.getReservationsDtoByClient(idClient);
    }
}