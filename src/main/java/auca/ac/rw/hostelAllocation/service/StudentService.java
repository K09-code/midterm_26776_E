package auca.ac.rw.hostelAllocation.service;

import java.util.List;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import auca.ac.rw.hostelAllocation.domain.Student;
import auca.ac.rw.hostelAllocation.domain.Village;
import auca.ac.rw.hostelAllocation.repository.StudentRepository;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private VillageService villageService;

    public Student save(UUID villageId, Student student) {
        if (studentRepository.existsByEmail(student.getEmail())) {
            throw new RuntimeException("Email already exists");
        }
        if (studentRepository.existsByRegNumber(student.getRegNumber())) {
            throw new RuntimeException("Reg number already exists");
        }
        Village village = villageService.getById(villageId);
        student.setVillage(village);
        return studentRepository.save(student);
    }

    public Page<Student> getAll(int page, int size, String sortBy) {
        return studentRepository.findAll(
            PageRequest.of(page, size, Sort.by(sortBy).ascending())
        );
    }

    public Student getById(UUID id) {
        return studentRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Student not found"));
    }

    public Student update(UUID id, Student updatedStudent) {
        Student existing = getById(id);
        existing.setFirstName(updatedStudent.getFirstName());
        existing.setLastName(updatedStudent.getLastName());
        existing.setEmail(updatedStudent.getEmail());
        existing.setPhoneNumber(updatedStudent.getPhoneNumber());
        existing.setGender(updatedStudent.getGender());
        return studentRepository.save(existing);
    }

    public void delete(UUID id) {
        studentRepository.deleteById(id);
    }

    public List<Student> getByProvinceName(String provinceName) {
        return studentRepository.findByVillage_Cell_Sector_District_Province_Name(provinceName);
    }

    public List<Student> getByProvinceCode(String provinceCode) {
        return studentRepository.findByVillage_Cell_Sector_District_Province_Code(provinceCode);
    }

    public List<Student> getByVillage(UUID villageId) {
        return studentRepository.findByVillage_Id(villageId);
    }
}
