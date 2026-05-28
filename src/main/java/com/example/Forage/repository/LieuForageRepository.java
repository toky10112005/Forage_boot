package com.example.Forage.repository;

import com.example.Forage.model.LieuForageModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LieuForageRepository extends JpaRepository<LieuForageModel, Long> {
    
}
