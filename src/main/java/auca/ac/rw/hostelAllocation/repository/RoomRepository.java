package auca.ac.rw.hostelAllocation.repository;

import java.util.UUID;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import auca.ac.rw.hostelAllocation.domain.Room;
import auca.ac.rw.hostelAllocation.Enums.ERoomStatus;

public interface RoomRepository extends JpaRepository<Room, UUID> {
    boolean existsByRoomNumber(String roomNumber);
    List<Room> findByStatus(ERoomStatus status); // get all available rooms
}
