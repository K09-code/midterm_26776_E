package auca.ac.rw.hostelAllocation.repository;

import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import auca.ac.rw.hostelAllocation.domain.Student;

public interface StudentRepository extends JpaRepository<Student, UUID> {
    boolean existsByEmail(String email); // checks if email already exists
    boolean existsByRegNumber(String regNumber);
    
    // Retrieve students by village
    List<Student> findByVillage_Id(UUID villageId);
    
    // This is the big one — retrieves all students by province name or code
    List<Student> findByVillage_Cell_Sector_District_Province_Name(String provinceName);
    List<Student> findByVillage_Cell_Sector_District_Province_Code(String provinceCode);
}
