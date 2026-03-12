package auca.ac.rw.hostelAllocation.controller;

import java.util.List;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import auca.ac.rw.hostelAllocation.domain.Room;
import auca.ac.rw.hostelAllocation.service.RoomService;

@RestController
@RequestMapping("/api/rooms")
public class RoomController {

    @Autowired
    private RoomService roomService;

    @PostMapping
    public Room create(@RequestBody Room room) {
        return roomService.save(room);
    }

    @GetMapping
    public List<Room> getAll() {
        return roomService.getAll();
    }

    @GetMapping("/{id}")
    public Room getById(@PathVariable UUID id) {
        return roomService.getById(id);
    }

    @GetMapping("/available")
    public List<Room> getAvailable() {
        return roomService.getAvailableRooms();
    }

    @PutMapping("/{id}")
    public Room update(@PathVariable UUID id, @RequestBody Room room) {
        return roomService.update(id, room);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable UUID id) {
        roomService.delete(id);
        return "Room deleted successfully";
    }

    @PutMapping("/{roomId}/amenities/{amenityId}")
    public Room addAmenity(@PathVariable UUID roomId, @PathVariable UUID amenityId) {
        return roomService.addAmenity(roomId, amenityId);
    }
}
