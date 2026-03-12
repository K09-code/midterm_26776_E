package auca.ac.rw.hostelAllocation.repository;

import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import auca.ac.rw.hostelAllocation.domain.Sector;

public interface SectorRepository extends JpaRepository<Sector, UUID> {
    boolean existsByCode(String code);
}
