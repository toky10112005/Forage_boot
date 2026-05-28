package com.example.Forage.repository;

import com.example.Forage.model.PersonneModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PersonneRepository extends JpaRepository<PersonneModel, Long> {
    
}
