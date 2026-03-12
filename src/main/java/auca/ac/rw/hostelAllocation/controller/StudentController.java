package auca.ac.rw.hostelAllocation.controller;

import java.util.List;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;
import auca.ac.rw.hostelAllocation.domain.Student;
import auca.ac.rw.hostelAllocation.service.StudentService;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @PostMapping("/{villageId}")
    public Student create(@PathVariable UUID villageId, @RequestBody Student student) {
        return studentService.save(villageId, student);
    }

    // Pagination and Sorting — 5 marks
    // Example: GET /api/students?page=0&size=10&sortBy=firstName
    @GetMapping
    public Page<Student> getAll(
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "10") int size,
        @RequestParam(defaultValue = "firstName") String sortBy
    ) {
        return studentService.getAll(page, size, sortBy);
    }

    @GetMapping("/{id}")
    public Student getById(@PathVariable UUID id) {
        return studentService.getById(id);
    }

    @PutMapping("/{id}")
    public Student update(@PathVariable UUID id, @RequestBody Student student) {
        return studentService.update(id, student);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable UUID id) {
        studentService.delete(id);
        return "Student deleted successfully";
    }

    // Retrieve by Province — 4 marks
    @GetMapping("/province/name/{provinceName}")
    public List<Student> getByProvinceName(@PathVariable String provinceName) {
        return studentService.getByProvinceName(provinceName);
    }

    @GetMapping("/province/code/{provinceCode}")
    public List<Student> getByProvinceCode(@PathVariable String provinceCode) {
        return studentService.getByProvinceCode(provinceCode);
    }

    @GetMapping("/village/{villageId}")
    public List<Student> getByVillage(@PathVariable UUID villageId) {
        return studentService.getByVillage(villageId);
    }
}
