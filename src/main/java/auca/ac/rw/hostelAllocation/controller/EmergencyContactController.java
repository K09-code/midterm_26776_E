package auca.ac.rw.hostelAllocation.controller;

import java.util.List;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import auca.ac.rw.hostelAllocation.domain.EmergencyContact;
import auca.ac.rw.hostelAllocation.service.EmergencyContactService;

@RestController
@RequestMapping("/api/emergency-contacts")
public class EmergencyContactController {

    @Autowired
    private EmergencyContactService emergencyContactService;

    @PostMapping("/{studentId}")
    public EmergencyContact create(
        @PathVariable UUID studentId,
        @RequestBody EmergencyContact contact
    ) {
        return emergencyContactService.save(studentId, contact);
    }

    @GetMapping
    public List<EmergencyContact> getAll() {
        return emergencyContactService.getAll();
    }

    @GetMapping("/{id}")
    public EmergencyContact getById(@PathVariable UUID id) {
        return emergencyContactService.getById(id);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable UUID id) {
        emergencyContactService.delete(id);
        return "Emergency contact deleted successfully";
    }
}
