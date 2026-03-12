package auca.ac.rw.hostelAllocation.service;

import java.util.List;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import auca.ac.rw.hostelAllocation.domain.Cell;
import auca.ac.rw.hostelAllocation.domain.Sector;
import auca.ac.rw.hostelAllocation.repository.CellRepository;

@Service
public class CellService {

    @Autowired
    private CellRepository cellRepository;

    @Autowired
    private SectorService sectorService;

    public Cell save(UUID sectorId, Cell cell) {
        if (cellRepository.existsByCode(cell.getCode())) {
            throw new RuntimeException("Cell with this code already exists");
        }
        Sector sector = sectorService.getById(sectorId);
        cell.setSector(sector);
        return cellRepository.save(cell);
    }

    public List<Cell> getAll() {
        return cellRepository.findAll();
    }

    public Cell getById(UUID id) {
        return cellRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Cell not found"));
    }

    public void delete(UUID id) {
        cellRepository.deleteById(id);
    }
}
