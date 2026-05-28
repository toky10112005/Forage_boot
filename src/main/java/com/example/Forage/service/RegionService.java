package com.example.Forage.service;

import com.example.Forage.repository.RegionRepository;
import com.example.Forage.model.RegionModel;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class RegionService {

    private final RegionRepository regionRepository;

    public RegionService(RegionRepository regionRepository) {
        this.regionRepository = regionRepository;
    }

    public List<RegionModel> getAllRegions() {
        return regionRepository.findAll();
    }

    public RegionModel createRegion(RegionModel region) {
        return regionRepository.save(region);
    }

}