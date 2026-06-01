
package project.portfolio.controller;
import java.util.List;
import java.util.Optional;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import project.portfolio.model.Room;
import project.portfolio.service.RoomService;

import lombok.AllArgsConstructor;


@AllArgsConstructor

@RestController
 @RequestMapping("/api/rooms")

public class RoomController {

    private RoomService roomService;
    
    @GetMapping
    List<Room> getAllRooms() {

        return roomService.getAllRooms();
    }
    @GetMapping("/{id}")
    Optional<Room> getRoomById(@PathVariable(value = "id") Long ID) {

        return roomService.getRoomById(ID);
    }
    @PostMapping
    Room createRoom (@RequestBody Room room){
        
        return roomService.createRoom(room);
    }
    @DeleteMapping("/{id}")
    void deleteRoom (@PathVariable(value = "id") Long ID){
        roomService.deleteRoom(ID);
    }
    @PutMapping("/{id}")
    Room updateRoom (@RequestBody Room room, @PathVariable(value = "id") Long ID){
        return roomService.updateRoom(room, ID);
    }
}
