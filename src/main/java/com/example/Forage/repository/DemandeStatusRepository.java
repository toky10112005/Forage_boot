package com.example.Forage.repository;

import com.example.Forage.model.DemandeStatusModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DemandeStatusRepository extends JpaRepository<DemandeStatusModel, Long> {
    List<DemandeStatusModel> findByDemandeId(Long demandeId);

    List<DemandeStatusModel> findByStatusId(Long statusId);
}
