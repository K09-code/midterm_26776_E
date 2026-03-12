package auca.ac.rw.hostelAllocation.service;

import java.util.List;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import auca.ac.rw.hostelAllocation.domain.Room;
import auca.ac.rw.hostelAllocation.domain.Amenity;
import auca.ac.rw.hostelAllocation.Enums.ERoomStatus;
import auca.ac.rw.hostelAllocation.repository.RoomRepository;

@Service
public class RoomService {

    @Autowired
    private RoomRepository roomRepository;

    @Autowired
    private AmenityService amenityService;

    public Room save(Room room) {
        if (roomRepository.existsByRoomNumber(room.getRoomNumber())) {
            throw new RuntimeException("Room number already exists");
        }
        return roomRepository.save(room);
    }

    public List<Room> getAll() {
        return roomRepository.findAll();
    }

    public Room getById(UUID id) {
        return roomRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Room not found"));
    }

    public List<Room> getAvailableRooms() {
        return roomRepository.findByStatus(ERoomStatus.AVAILABLE);
    }

    public Room update(UUID id, Room updatedRoom) {
        Room existing = getById(id);
        existing.setRoomNumber(updatedRoom.getRoomNumber());
        existing.setFloor(updatedRoom.getFloor());
        existing.setCapacity(updatedRoom.getCapacity());
        existing.setStatus(updatedRoom.getStatus());
        return roomRepository.save(existing);
    }

    public void delete(UUID id) {
        roomRepository.deleteById(id);
    }

    public Room addAmenity(UUID roomId, UUID amenityId) {
        Room room = getById(roomId);
        Amenity amenity = amenityService.getById(amenityId);
        room.getAmenities().add(amenity);
        return roomRepository.save(room);
    }
}
