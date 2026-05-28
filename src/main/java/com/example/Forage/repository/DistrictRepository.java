package com.example.Forage.repository;

import com.example.Forage.model.DistrictModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DistrictRepository extends JpaRepository<DistrictModel, Long> {
    List<DistrictModel> findByRegionId(Long regionId);
}