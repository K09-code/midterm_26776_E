package auca.ac.rw.hostelAllocation.repository;

import java.util.UUID;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import auca.ac.rw.hostelAllocation.domain.Allocation;
import auca.ac.rw.hostelAllocation.Enums.EAllocationStatus;

public interface AllocationRepository extends JpaRepository<Allocation, UUID> {
    List<Allocation> findByStudent_Id(UUID studentId);
    boolean existsByStudent_IdAndStatus(UUID studentId, EAllocationStatus status);
}
