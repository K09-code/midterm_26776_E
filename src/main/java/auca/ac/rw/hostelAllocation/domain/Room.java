package auca.ac.rw.hostelAllocation.domain;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import auca.ac.rw.hostelAllocation.Enums.ERoomStatus;

@Entity
@Table(name = "rooms")
public class Room {

    @Id
    @Column(name = "room_id")
    private UUID id = UUID.randomUUID();

    @Column(name = "room_number", unique = true)
    private String roomNumber;

    @Column(name = "floor")
    private int floor;

    @Column(name = "capacity")
    private int capacity;

    @Enumerated(EnumType.STRING)
    @Column(name = "status")
    private ERoomStatus status = ERoomStatus.AVAILABLE; // default is available

    @ManyToMany // a room has many amenities, an amenity belongs to many rooms
    private Set<Amenity> amenities = new HashSet<>();

    // Getters and Setters
    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public String getRoomNumber() { return roomNumber; }
    public void setRoomNumber(String roomNumber) { this.roomNumber = roomNumber; }

    public int getFloor() { return floor; }
    public void setFloor(int floor) { this.floor = floor; }

    public int getCapacity() { return capacity; }
    public void setCapacity(int capacity) { this.capacity = capacity; }

    public ERoomStatus getStatus() { return status; }
    public void setStatus(ERoomStatus status) { this.status = status; }

    public Set<Amenity> getAmenities() { return amenities; }
    public void setAmenities(Set<Amenity> amenities) { this.amenities = amenities; }
}
