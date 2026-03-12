package auca.ac.rw.hostelAllocation.service;

import java.util.List;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import auca.ac.rw.hostelAllocation.domain.District;
import auca.ac.rw.hostelAllocation.domain.Province;
import auca.ac.rw.hostelAllocation.repository.DistrictRepository;

@Service
public class DistrictService {

    @Autowired
    private DistrictRepository districtRepository;

    @Autowired
    private ProvinceService provinceService;

    public District save(UUID provinceId, District district) {
        if (districtRepository.existsByCode(district.getCode())) {
            throw new RuntimeException("District with this code already exists");
        }
        Province province = provinceService.getById(provinceId);
        district.setProvince(province);
        return districtRepository.save(district);
    }

    public List<District> getAll() {
        return districtRepository.findAll();
    }

    public District getById(UUID id) {
        return districtRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("District not found"));
    }

    public void delete(UUID id) {
        districtRepository.deleteById(id);
    }
}
