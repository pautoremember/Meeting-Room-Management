package project.portfolio.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import project.portfolio.model.Reservation;

@Repository
public interface ReservationRepository extends JpaRepository<Reservation, String> {}