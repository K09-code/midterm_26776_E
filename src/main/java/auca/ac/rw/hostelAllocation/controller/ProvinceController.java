package auca.ac.rw.hostelAllocation.controller;

import java.util.List;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import auca.ac.rw.hostelAllocation.domain.Province;
import auca.ac.rw.hostelAllocation.service.ProvinceService;

@RestController
@RequestMapping("/api/provinces")
public class ProvinceController {

    @Autowired
    private ProvinceService provinceService;

    @PostMapping
    public Province create(@RequestBody Province province) {
        return provinceService.save(province);
    }

    @GetMapping
    public List<Province> getAll() {
        return provinceService.getAll();
    }

    @GetMapping("/{id}")
    public Province getById(@PathVariable UUID id) {
        return provinceService.getById(id);
    }

    @PutMapping("/{id}")
    public Province update(@PathVariable UUID id, @RequestBody Province province) {
        return provinceService.update(id, province);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable UUID id) {
        provinceService.delete(id);
        return "Province deleted successfully";
    }
}
