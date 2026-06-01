package project.portfolio.controller;

import project.portfolio.model.Reservation;
import project.portfolio.service.ReservationService;
import org.springframework.web.bind.annotation.*;
import lombok.AllArgsConstructor;
import java.util.List;
import java.util.Optional;

@AllArgsConstructor
@RestController
@RequestMapping("/api/reservations")
public class ReservationController {
    private ReservationService reservationService;

    @GetMapping
    public List<Reservation> getAllReservations() { return reservationService.getAllReservations(); }

    @GetMapping("/{id}")
    public Optional<Reservation> getReservationById(@PathVariable String id) { return reservationService.getReservationById(id); }

    @PostMapping
    public Reservation createReservation(@RequestBody Reservation reservation) { return reservationService.createReservation(reservation); }

    @DeleteMapping("/{id}")
    public void deleteReservation(@PathVariable String id) { reservationService.deleteReservation(id); }

    @PutMapping("/{id}")
    public Reservation updateReservation(@RequestBody Reservation reservation, @PathVariable String id) { return reservationService.updateReservation(reservation, id); }
}