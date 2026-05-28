package com.example.Forage.service;

import com.example.Forage.model.DemandeStatusModel;
import com.example.Forage.repository.DemandeStatusRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DemandeStatusService {
    private final DemandeStatusRepository demandeStatusRepository;

    public DemandeStatusService(DemandeStatusRepository demandeStatusRepository) {
        this.demandeStatusRepository = demandeStatusRepository;
    }

    public List<DemandeStatusModel> getAllDemandeStatuses() {
        return demandeStatusRepository.findAll();
    }

    public Optional<DemandeStatusModel> getDemandeStatusById(Long id) {
        return demandeStatusRepository.findById(id);
    }

    public List<DemandeStatusModel> getByDemandeId(Long demandeId) {
        return demandeStatusRepository.findByDemandeId(demandeId);
    }

    public List<DemandeStatusModel> getByStatusId(Long statusId) {
        return demandeStatusRepository.findByStatusId(statusId);
    }

    public DemandeStatusModel createDemandeStatus(DemandeStatusModel demandeStatus) {
        return demandeStatusRepository.save(demandeStatus);
    }
}
