package auca.ac.rw.hostelAllocation.repository;

import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import auca.ac.rw.hostelAllocation.domain.Cell;

public interface CellRepository extends JpaRepository<Cell, UUID> {
    boolean existsByCode(String code);
}
