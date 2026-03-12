package auca.ac.rw.hostelAllocation.controller;

import java.util.List;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import auca.ac.rw.hostelAllocation.domain.Cell;
import auca.ac.rw.hostelAllocation.service.CellService;

@RestController
@RequestMapping("/api/cells")
public class CellController {

    @Autowired
    private CellService cellService;

    @PostMapping("/{sectorId}")
    public Cell create(@PathVariable UUID sectorId, @RequestBody Cell cell) {
        return cellService.save(sectorId, cell);
    }

    @GetMapping
    public List<Cell> getAll() {
        return cellService.getAll();
    }

    @GetMapping("/{id}")
    public Cell getById(@PathVariable UUID id) {
        return cellService.getById(id);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable UUID id) {
        cellService.delete(id);
        return "Cell deleted successfully";
    }
}
