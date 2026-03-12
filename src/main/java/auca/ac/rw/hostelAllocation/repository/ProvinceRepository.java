package auca.ac.rw.hostelAllocation.repository;

import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import auca.ac.rw.hostelAllocation.domain.Province;

public interface ProvinceRepository extends JpaRepository<Province, UUID> {
    boolean existsByCode(String code); // checks if province code already exists
    Province findByCode(String code);
    Province findByName(String name);
}
