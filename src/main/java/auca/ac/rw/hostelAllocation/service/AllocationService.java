package auca.ac.rw.hostelAllocation.service;

import java.util.List;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import auca.ac.rw.hostelAllocation.domain.Allocation;
import auca.ac.rw.hostelAllocation.domain.Room;
import auca.ac.rw.hostelAllocation.domain.Student;
import auca.ac.rw.hostelAllocation.Enums.EAllocationStatus;
import auca.ac.rw.hostelAllocation.Enums.ERoomStatus;
import auca.ac.rw.hostelAllocation.repository.AllocationRepository;

@Service
public class AllocationService {

    @Autowired
    private AllocationRepository allocationRepository;

    @Autowired
    private StudentService studentService;

    @Autowired
    private RoomService roomService;

    public Allocation allocate(UUID studentId, UUID roomId, Allocation allocation) {
        // check student exists
        Student student = studentService.getById(studentId);

        // check student doesn't already have an active allocation
        if (allocationRepository.existsByStudent_IdAndStatus(studentId, EAllocationStatus.ACTIVE)) {
            throw new RuntimeException("Student already has an active allocation");
        }

        // check room exists and is available
        Room room = roomService.getById(roomId);
        if (room.getStatus() != ERoomStatus.AVAILABLE) {
            throw new RuntimeException("Room is not available");
        }

        // link student and room
        allocation.setStudent(student);
        allocation.setRoom(room);
        allocation.setStatus(EAllocationStatus.ACTIVE);

        // change room status to occupied
        room.setStatus(ERoomStatus.OCCUPIED);
        roomService.update(roomId, room);

        return allocationRepository.save(allocation);
    }

    public List<Allocation> getAll() {
        return allocationRepository.findAll();
    }

    public List<Allocation> getByStudent(UUID studentId) {
        return allocationRepository.findByStudent_Id(studentId);
    }

    public Allocation release(UUID allocationId) {
        Allocation allocation = allocationRepository.findById(allocationId)
            .orElseThrow(() -> new RuntimeException("Allocation not found"));

        allocation.setStatus(EAllocationStatus.RELEASED);

        // set room back to available
        Room room = allocation.getRoom();
        room.setStatus(ERoomStatus.AVAILABLE);
        roomService.update(room.getId(), room);

        return allocationRepository.save(allocation);
    }
}
