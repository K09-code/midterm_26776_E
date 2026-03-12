package auca.ac.rw.hostelAllocation.service;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import auca.ac.rw.hostelAllocation.domain.Province;
import auca.ac.rw.hostelAllocation.repository.ProvinceRepository;

@Service
public class ProvinceService {

    @Autowired
    private ProvinceRepository provinceRepository;

    public Province save(Province province) {
        if (provinceRepository.existsByCode(province.getCode())) {
            throw new RuntimeException("Province with this code already exists");
        }
        return provinceRepository.save(province);
    }

    public List<Province> getAll() {
        return provinceRepository.findAll();
    }

    public Province getById(UUID id) {
        return provinceRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Province not found"));
    }

    public Province update(UUID id, Province updatedProvince) {
        Province existing = getById(id);
        existing.setName(updatedProvince.getName());
        existing.setCode(updatedProvince.getCode());
        return provinceRepository.save(existing);
    }

    public void delete(UUID id) {
        provinceRepository.deleteById(id);
    }
}
