package auca.ac.rw.hostelAllocation.controller;

import java.util.List;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import auca.ac.rw.hostelAllocation.domain.District;
import auca.ac.rw.hostelAllocation.service.DistrictService;

@RestController
@RequestMapping("/api/districts")
public class DistrictController {

    @Autowired
    private DistrictService districtService;

    @PostMapping("/{provinceId}")
    public District create(@PathVariable UUID provinceId, @RequestBody District district) {
        return districtService.save(provinceId, district);
    }

    @GetMapping
    public List<District> getAll() {
        return districtService.getAll();
    }

    @GetMapping("/{id}")
    public District getById(@PathVariable UUID id) {
        return districtService.getById(id);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable UUID id) {
        districtService.delete(id);
        return "District deleted successfully";
    }
}
