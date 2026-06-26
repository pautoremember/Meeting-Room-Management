package project.portfolio.service;

import project.portfolio.model.Room;
import project.portfolio.repository.RoomRepository;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RoomService {
    
    @Autowired
    private RoomRepository roomRepository;

    public List<Room> getAllRooms() {

        return roomRepository.findAll();
    }

    public Optional<Room> getRoomById( Long ID) {

        return roomRepository.findById(ID);
    }
    
    public Room createRoom (Room room){
        
        return roomRepository.save(room);
    }

    public void deleteRoom (Long ID){
        roomRepository.deleteById(ID);

    }

    public Room updateRoom (Room room, Long ID){
        return roomRepository.save(room);
        
    }

}
