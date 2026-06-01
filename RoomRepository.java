package project.portfolio.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import project.portfolio.model.Room;


    
    @Repository
public interface RoomRepository extends JpaRepository<Room, Long> {

        Room save();

}
