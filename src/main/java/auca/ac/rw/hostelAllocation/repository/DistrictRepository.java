package auca.ac.rw.hostelAllocation.repository;

import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import auca.ac.rw.hostelAllocation.domain.District;

public interface DistrictRepository extends JpaRepository<District, UUID> {
    boolean existsByCode(String code);
}
