package auca.ac.rw.hostelAllocation.controller;

import java.util.List;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import auca.ac.rw.hostelAllocation.domain.Amenity;
import auca.ac.rw.hostelAllocation.service.AmenityService;

@RestController
@RequestMapping("/api/amenities")
public class AmenityController {

    @Autowired
    private AmenityService amenityService;

    @PostMapping
    public Amenity create(@RequestBody Amenity amenity) {
        return amenityService.save(amenity);
    }

    @GetMapping
    public List<Amenity> getAll() {
        return amenityService.getAll();
    }

    @GetMapping("/{id}")
    public Amenity getById(@PathVariable UUID id) {
        return amenityService.getById(id);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable UUID id) {
        amenityService.delete(id);
        return "Amenity deleted successfully";
    }
}
