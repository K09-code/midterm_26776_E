package auca.ac.rw.hostelAllocation.service;

import java.util.List;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import auca.ac.rw.hostelAllocation.domain.Amenity;
import auca.ac.rw.hostelAllocation.repository.AmenityRepository;

@Service
public class AmenityService {

    @Autowired
    private AmenityRepository amenityRepository;

    public Amenity save(Amenity amenity) {
        if (amenityRepository.existsByName(amenity.getName())) {
            throw new RuntimeException("Amenity already exists");
        }
        return amenityRepository.save(amenity);
    }

    public List<Amenity> getAll() {
        return amenityRepository.findAll();
    }

    public Amenity getById(UUID id) {
        return amenityRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Amenity not found"));
    }

    public void delete(UUID id) {
        amenityRepository.deleteById(id);
    }
}
