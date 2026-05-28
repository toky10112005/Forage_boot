package com.example.Forage.service;

import com.example.Forage.repository.LieuForageRepository;
import com.example.Forage.model.LieuForageModel;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class LieuForageService {
    private final LieuForageRepository lieuForageRepository;    

    public LieuForageService(LieuForageRepository lieuForageRepository) {
        this.lieuForageRepository = lieuForageRepository;
    }

    public List<LieuForageModel> getAllLieuForages() {
        return lieuForageRepository.findAll();
    }

    public LieuForageModel createLieuForage(LieuForageModel lieuForage) {
        return lieuForageRepository.save(lieuForage);
    }
}
