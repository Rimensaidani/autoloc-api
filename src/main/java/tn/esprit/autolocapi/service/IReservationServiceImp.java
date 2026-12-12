package tn.esprit.autolocapi.service;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autolocapi.domain.Reservation;
import tn.esprit.autolocapi.domain.Vehicule;
import tn.esprit.autolocapi.dto.ReservationResponseDto;
import tn.esprit.autolocapi.mapper.ReservationMapper;
import tn.esprit.autolocapi.repository.ReservationRepository;

import java.time.LocalDate;
import java.util.List;

@Service
@AllArgsConstructor
public class IReservationServiceImp implements IReservationService {

    private final ReservationRepository reservationRepository;
    private final ReservationMapper reservationMapper;

    @Override
    public Reservation ajouterReservation(Reservation reservation) {
        return reservationRepository.save(reservation);
    }

    @Override
    public Reservation modifierReservation(Reservation reservation) {
        return reservationRepository.save(reservation);
    }

    @Override
    public Reservation getReservationById(Long id) {
        return reservationRepository.findById(id).orElse(null);
    }

    @Override
    public List<Reservation> getAllReservation() {
        return reservationRepository.findAll();
    }

    @Override
    public void supprimerReservationById(Long id) {
        reservationRepository.deleteById(id);
    }

    @Override
    public List<Reservation> debutApres(LocalDate date) {
        return reservationRepository.findByDateDebutAfter(date);
    }

    @Override
    public List<Reservation> finAvant(LocalDate date) {
        return reservationRepository.findByDateFinBefore(date);
    }

    @Override
    public List<Reservation> getReservationsByClient(Long idClient) {
        return reservationRepository.getReservationsByClient(idClient);
    }

    @Override
    public List<Object[]> countReservationsByClient() {
        return reservationRepository.countReservationsByClient();
    }

    @Override
    public List<ReservationResponseDto> getAllReservationsDto() {
        return reservationMapper.toResponseDtoList(reservationRepository.findAll());
    }

    @Override
    public List<ReservationResponseDto> getReservationsDtoByClient(Long idClient) {
        return reservationMapper.toResponseDtoList(reservationRepository.findByClientIdClient(idClient));
    }

}
