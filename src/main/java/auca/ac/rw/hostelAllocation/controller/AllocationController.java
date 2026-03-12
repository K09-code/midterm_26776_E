package auca.ac.rw.hostelAllocation.controller;

import java.util.List;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import auca.ac.rw.hostelAllocation.domain.Allocation;
import auca.ac.rw.hostelAllocation.service.AllocationService;

@RestController
@RequestMapping("/api/allocations")
public class AllocationController {

    @Autowired
    private AllocationService allocationService;

    @PostMapping("/{studentId}/{roomId}")
    public Allocation allocate(
        @PathVariable UUID studentId,
        @PathVariable UUID roomId,
        @RequestBody Allocation allocation
    ) {
        return allocationService.allocate(studentId, roomId, allocation);
    }

    @GetMapping
    public List<Allocation> getAll() {
        return allocationService.getAll();
    }

    @GetMapping("/student/{studentId}")
    public List<Allocation> getByStudent(@PathVariable UUID studentId) {
        return allocationService.getByStudent(studentId);
    }

    // Release a room
    @PutMapping("/release/{allocationId}")
    public Allocation release(@PathVariable UUID allocationId) {
        return allocationService.release(allocationId);
    }
}
