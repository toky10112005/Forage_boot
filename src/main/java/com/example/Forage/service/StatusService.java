package com.example.Forage.service;

import com.example.Forage.model.StatusModel;
import com.example.Forage.repository.StatusRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StatusService {
    private final StatusRepository statusRepository;

    public StatusService(StatusRepository statusRepository) {
        this.statusRepository = statusRepository;
    }

    public List<StatusModel> getAllStatuses() {
        return statusRepository.findAll();
    }

    public Optional<StatusModel> getStatusById(Long id) {
        return statusRepository.findById(id);
    }

    public StatusModel createStatus(StatusModel status) {
        return statusRepository.save(status);
    }
}
