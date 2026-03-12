package auca.ac.rw.hostelAllocation.service;

import java.util.List;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import auca.ac.rw.hostelAllocation.domain.Village;
import auca.ac.rw.hostelAllocation.domain.Cell;
import auca.ac.rw.hostelAllocation.repository.VillageRepository;

@Service
public class VillageService {

    @Autowired
    private VillageRepository villageRepository;

    @Autowired
    private CellService cellService;

    public Village save(UUID cellId, Village village) {
        if (villageRepository.existsByCode(village.getCode())) {
            throw new RuntimeException("Village with this code already exists");
        }
        Cell cell = cellService.getById(cellId);
        village.setCell(cell);
        return villageRepository.save(village);
    }

    public List<Village> getAll() {
        return villageRepository.findAll();
    }

    public Village getById(UUID id) {
        return villageRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Village not found"));
    }

    public void delete(UUID id) {
        villageRepository.deleteById(id);
    }
}
