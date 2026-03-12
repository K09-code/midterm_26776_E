package auca.ac.rw.hostelAllocation.repository;

import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import auca.ac.rw.hostelAllocation.domain.EmergencyContact;

public interface EmergencyContactRepository extends JpaRepository<EmergencyContact, UUID> {
    boolean existsByStudent_Id(UUID studentId);
}
