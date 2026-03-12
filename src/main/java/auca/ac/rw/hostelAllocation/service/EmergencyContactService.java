package auca.ac.rw.hostelAllocation.service;

import java.util.List;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import auca.ac.rw.hostelAllocation.domain.EmergencyContact;
import auca.ac.rw.hostelAllocation.domain.Student;
import auca.ac.rw.hostelAllocation.repository.EmergencyContactRepository;

@Service
public class EmergencyContactService {

    @Autowired
    private EmergencyContactRepository emergencyContactRepository;

    @Autowired
    private StudentService studentService;

    public EmergencyContact save(UUID studentId, EmergencyContact contact) {
        // one student can only have one emergency contact
        if (emergencyContactRepository.existsByStudent_Id(studentId)) {
            throw new RuntimeException("Student already has an emergency contact");
        }
        Student student = studentService.getById(studentId);
        contact.setStudent(student);
        return emergencyContactRepository.save(contact);
    }

    public List<EmergencyContact> getAll() {
        return emergencyContactRepository.findAll();
    }

    public EmergencyContact getById(UUID id) {
        return emergencyContactRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Emergency contact not found"));
    }

    public void delete(UUID id) {
        emergencyContactRepository.deleteById(id);
    }
}
