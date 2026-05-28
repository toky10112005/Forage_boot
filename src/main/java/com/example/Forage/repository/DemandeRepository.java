package com.example.Forage.repository;

import com.example.Forage.model.DemandeModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DemandeRepository extends JpaRepository<DemandeModel, Long> {
    
}
