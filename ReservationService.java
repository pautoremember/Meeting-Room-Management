package project.portfolio.service;

import project.portfolio.model.Reservation;
import project.portfolio.repository.ReservationRepository;
import org.springframework.stereotype.Service;
import lombok.AllArgsConstructor;
import java.util.List;
import java.util.Optional;

@AllArgsConstructor
@Service
public class ReservationService {
    private ReservationRepository reservationRepository;

    public List<Reservation> getAllReservations() { return reservationRepository.findAll(); }
    public Optional<Reservation> getReservationById(String id) { return reservationRepository.findById(id); }
    public Reservation createReservation(Reservation reservation) { return reservationRepository.save(reservation); }
    public void deleteReservation(String id) { reservationRepository.deleteById(id); }
    public Reservation updateReservation(Reservation reservation, String id) { return reservationRepository.save(reservation); }
}
