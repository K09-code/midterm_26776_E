package auca.ac.rw.hostelAllocation.repository;

import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import auca.ac.rw.hostelAllocation.domain.Amenity;

public interface AmenityRepository extends JpaRepository<Amenity, UUID> {
    boolean existsByName(String name);
}
