package com.example.Forage.repository;

import com.example.Forage.model.CommuneModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CommuneRepository extends JpaRepository<CommuneModel, Long> {
    List<CommuneModel> findByDistrictId(Long districtId);
}