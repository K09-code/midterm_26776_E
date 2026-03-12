package auca.ac.rw.hostelAllocation.controller;

import java.util.List;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import auca.ac.rw.hostelAllocation.domain.Sector;
import auca.ac.rw.hostelAllocation.service.SectorService;

@RestController
@RequestMapping("/api/sectors")
public class SectorController {

    @Autowired
    private SectorService sectorService;

    @PostMapping("/{districtId}")
    public Sector create(@PathVariable UUID districtId, @RequestBody Sector sector) {
        return sectorService.save(districtId, sector);
    }

    @GetMapping
    public List<Sector> getAll() {
        return sectorService.getAll();
    }

    @GetMapping("/{id}")
    public Sector getById(@PathVariable UUID id) {
        return sectorService.getById(id);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable UUID id) {
        sectorService.delete(id);
        return "Sector deleted successfully";
    }
}
