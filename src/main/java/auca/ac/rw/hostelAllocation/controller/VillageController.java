package auca.ac.rw.hostelAllocation.controller;

import java.util.List;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import auca.ac.rw.hostelAllocation.domain.Village;
import auca.ac.rw.hostelAllocation.service.VillageService;

@RestController
@RequestMapping("/api/villages")
public class VillageController {

    @Autowired
    private VillageService villageService;

    @PostMapping("/{cellId}")
    public Village create(@PathVariable UUID cellId, @RequestBody Village village) {
        return villageService.save(cellId, village);
    }

    @GetMapping
    public List<Village> getAll() {
        return villageService.getAll();
    }

    @GetMapping("/{id}")
    public Village getById(@PathVariable UUID id) {
        return villageService.getById(id);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable UUID id) {
        villageService.delete(id);
        return "Village deleted successfully";
    }
}
