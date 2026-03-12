package auca.ac.rw.hostelAllocation.domain;

import java.time.LocalDate;
import java.util.UUID;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import auca.ac.rw.hostelAllocation.Enums.EAllocationStatus;

@Entity
@Table(name = "allocations")
public class Allocation {

    @Id
    @Column(name = "allocation_id")
    private UUID id = UUID.randomUUID();

    @Column(name = "allocation_date")
    private LocalDate allocationDate;

    @Column(name = "release_date")
    private LocalDate releaseDate;

    @Enumerated(EnumType.STRING)
    @Column(name = "status")
    private EAllocationStatus status = EAllocationStatus.ACTIVE;

    @ManyToOne // many allocations can belong to one student
    @JoinColumn(name = "student_id")
    private Student student;

    @ManyToOne // many allocations can belong to one room
    @JoinColumn(name = "room_id")
    private Room room;

    // Getters and Setters
    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public LocalDate getAllocationDate() { return allocationDate; }
    public void setAllocationDate(LocalDate allocationDate) { this.allocationDate = allocationDate; }

    public LocalDate getReleaseDate() { return releaseDate; }
    public void setReleaseDate(LocalDate releaseDate) { this.releaseDate = releaseDate; }

    public EAllocationStatus getStatus() { return status; }
    public void setStatus(EAllocationStatus status) { this.status = status; }

    public Student getStudent() { return student; }
    public void setStudent(Student student) { this.student = student; }

    public Room getRoom() { return room; }
    public void setRoom(Room room) { this.room = room; }
}
