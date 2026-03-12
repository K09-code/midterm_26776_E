package auca.ac.rw.hostelAllocation.repository;

import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import auca.ac.rw.hostelAllocation.domain.Village;

public interface VillageRepository extends JpaRepository<Village, UUID> {
    boolean existsByCode(String code);
}
