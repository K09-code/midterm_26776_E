package auca.ac.rw.hostelAllocation.service;

import java.util.List;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import auca.ac.rw.hostelAllocation.domain.Sector;
import auca.ac.rw.hostelAllocation.domain.District;
import auca.ac.rw.hostelAllocation.repository.SectorRepository;

@Service
public class SectorService {

    @Autowired
    private SectorRepository sectorRepository;

    @Autowired
    private DistrictService districtService;

    public Sector save(UUID districtId, Sector sector) {
        if (sectorRepository.existsByCode(sector.getCode())) {
            throw new RuntimeException("Sector with this code already exists");
        }
        District district = districtService.getById(districtId);
        sector.setDistrict(district);
        return sectorRepository.save(sector);
    }

    public List<Sector> getAll() {
        return sectorRepository.findAll();
    }

    public Sector getById(UUID id) {
        return sectorRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Sector not found"));
    }

    public void delete(UUID id) {
        sectorRepository.deleteById(id);
    }
}
