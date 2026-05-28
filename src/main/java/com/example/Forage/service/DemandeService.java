package com.example.Forage.service;

import com.example.Forage.repository.DemandeRepository;
import com.example.Forage.model.EmployeeModel;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class DemandeService {
    public final DemandeRepository demandeRepository;

    public DemandeService(DemandeRepository demandeRepository) {
        this.demandeRepository = demandeRepository;
    }

    
}
